package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PAttendanceMapper;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.domain.PAttendance;
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IPAttendanceService;

/**
 * 考勤记录服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PAttendanceServiceImpl implements IPAttendanceService
{
    @Autowired
    private PAttendanceMapper attendanceMapper;

    @Autowired
    private PSchedulingMapper schedulingMapper;

    @Override
    public List<PAttendance> selectPAttendanceList(PAttendance attendance)
    {
        return attendanceMapper.selectPAttendanceList(attendance);
    }

    @Override
    public PAttendance selectPAttendanceById(Long id)
    {
        return attendanceMapper.selectPAttendanceById(id);
    }

    @Override
    public int insertPAttendance(PAttendance attendance)
    {
        return attendanceMapper.insertPAttendance(attendance);
    }

    @Override
    public int updatePAttendance(PAttendance attendance)
    {
        return attendanceMapper.updatePAttendance(attendance);
    }

    @Override
    public int deletePAttendanceById(Long id)
    {
        return attendanceMapper.deletePAttendanceById(id);
    }

    @Override
    public int deletePAttendanceByIds(Long[] ids)
    {
        return attendanceMapper.deletePAttendanceByIds(ids);
    }

    @Override
    public PAttendance selectPAttendanceBySchedulingId(Long schedulingId)
    {
        return attendanceMapper.selectPAttendanceBySchedulingId(schedulingId);
    }

    @Override
    public int autoGenerateAttendance(String date)
    {
        // 根据日期查询排班记录
        PScheduling scheduling = new PScheduling();
        scheduling.setSchedulingDate(date);
        List<PScheduling> schedulingList = schedulingMapper.selectPSchedulingList(scheduling);

        int count = 0;
        for (PScheduling s : schedulingList) {
            // 检查是否已存在考勤记录
            PAttendance existingAttendance = attendanceMapper.selectPAttendanceBySchedulingId(s.getId());
            if (existingAttendance == null) {
                // 创建新的考勤记录
                PAttendance attendance = new PAttendance();
                attendance.setSectionId(s.getSectionId());
                attendance.setSectionName(s.getSectionName());
                attendance.setDoctorId(s.getDoctorId());
                attendance.setDoctorName(s.getDoctorName());
                attendance.setSchedulingId(s.getId());
                attendance.setAttendanceDate(s.getSchedulingDate());
                attendance.setStatus("0"); // 默认正常
                attendance.setRemark("自动生成");
                
                count += attendanceMapper.insertPAttendance(attendance);
            }
        }
        return count;
    }

    @Override
    public int batchUpdateAttendanceStatus(List<PAttendance> attendanceList)
    {
        int count = 0;
        for (PAttendance attendance : attendanceList) {
            count += attendanceMapper.updatePAttendance(attendance);
        }
        return count;
    }
}