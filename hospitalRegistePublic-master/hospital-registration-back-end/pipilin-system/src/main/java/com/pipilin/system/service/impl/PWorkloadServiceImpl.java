package com.pipilin.system.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PWorkloadMapper;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.domain.PWorkload;
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IPWorkloadService;

/**
 * 工作量统计服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PWorkloadServiceImpl implements IPWorkloadService
{
    @Autowired
    private PWorkloadMapper workloadMapper;

    @Autowired
    private PSchedulingMapper schedulingMapper;

    // 夜班费标准（可根据实际情况调整）
    private static final BigDecimal NIGHT_SHIFT_FEE_STANDARD = new BigDecimal(100);

    @Override
    public List<PWorkload> selectPWorkloadList(PWorkload workload)
    {
        return workloadMapper.selectPWorkloadList(workload);
    }

    @Override
    public PWorkload selectPWorkloadById(Long id)
    {
        return workloadMapper.selectPWorkloadById(id);
    }

    @Override
    public int insertPWorkload(PWorkload workload)
    {
        return workloadMapper.insertPWorkload(workload);
    }

    @Override
    public int updatePWorkload(PWorkload workload)
    {
        return workloadMapper.updatePWorkload(workload);
    }

    @Override
    public int deletePWorkloadById(Long id)
    {
        return workloadMapper.deletePWorkloadById(id);
    }

    @Override
    public int deletePWorkloadByIds(Long[] ids)
    {
        return workloadMapper.deletePWorkloadByIds(ids);
    }

    @Override
    public PWorkload selectPWorkloadByDoctorIdAndMonth(Long doctorId, String statisticsMonth)
    {
        return workloadMapper.selectPWorkloadByDoctorIdAndMonth(doctorId, statisticsMonth);
    }

    @Override
    public int calculateWorkloadAndFee(Long doctorId, String statisticsMonth)
    {
        // 查询该医生该月份的所有排班记录
        PScheduling scheduling = new PScheduling();
        scheduling.setDoctorId(doctorId);
        scheduling.setSchedulingDate(statisticsMonth + "%"); // 模糊查询该月份
        List<PScheduling> schedulingList = schedulingMapper.selectPSchedulingList(scheduling);

        if (schedulingList.isEmpty()) {
            return 0;
        }

        // 计算总工作量和夜班次数
        int totalWorkload = schedulingList.size();
        int nightShiftCount = 0;

        for (PScheduling s : schedulingList) {
            // 简单判断是否为夜班（可根据实际排班类型判断）
            if (s.getSchedulingTypeName() != null && s.getSchedulingTypeName().contains("夜")) {
                nightShiftCount++;
            }
        }

        // 计算夜班费和总费用
        BigDecimal nightShiftFee = NIGHT_SHIFT_FEE_STANDARD.multiply(new BigDecimal(nightShiftCount));
        BigDecimal totalFee = nightShiftFee;

        // 查询是否已存在该医生该月份的工作量记录
        PWorkload existingWorkload = workloadMapper.selectPWorkloadByDoctorIdAndMonth(doctorId, statisticsMonth);

        if (existingWorkload != null) {
            // 更新现有记录
            existingWorkload.setTotalWorkload(totalWorkload);
            existingWorkload.setNightShiftCount(nightShiftCount);
            existingWorkload.setNightShiftFee(nightShiftFee);
            existingWorkload.setTotalFee(totalFee);
            return workloadMapper.updatePWorkload(existingWorkload);
        } else {
            // 创建新记录
            PScheduling firstScheduling = schedulingList.get(0);
            PWorkload newWorkload = new PWorkload();
            newWorkload.setSectionId(firstScheduling.getSectionId());
            newWorkload.setSectionName(firstScheduling.getSectionName());
            newWorkload.setDoctorId(doctorId);
            newWorkload.setDoctorName(firstScheduling.getDoctorName());
            newWorkload.setStatisticsMonth(statisticsMonth);
            newWorkload.setTotalWorkload(totalWorkload);
            newWorkload.setNightShiftCount(nightShiftCount);
            newWorkload.setNightShiftFee(nightShiftFee);
            newWorkload.setTotalFee(totalFee);
            return workloadMapper.insertPWorkload(newWorkload);
        }
    }

    @Override
    public int batchCalculateSectionWorkload(Long sectionId, String statisticsMonth)
    {
        // 查询该科室该月份的所有排班记录
        PScheduling scheduling = new PScheduling();
        scheduling.setSectionId(sectionId);
        scheduling.setSchedulingDate(statisticsMonth + "%");
        List<PScheduling> schedulingList = schedulingMapper.selectPSchedulingList(scheduling);

        // 按医生ID分组计算
        java.util.Map<Long, List<PScheduling>> doctorSchedulingMap = new java.util.HashMap<>();
        for (PScheduling s : schedulingList) {
            doctorSchedulingMap.computeIfAbsent(s.getDoctorId(), k -> new java.util.ArrayList<>()).add(s);
        }

        int count = 0;
        for (Long doctorId : doctorSchedulingMap.keySet()) {
            count += calculateWorkloadAndFee(doctorId, statisticsMonth);
        }

        return count;
    }

    @Override
    public int calculateHospitalWorkload(String statisticsMonth)
    {
        // 查询全院该月份的所有排班记录
        PScheduling scheduling = new PScheduling();
        scheduling.setSchedulingDate(statisticsMonth + "%");
        List<PScheduling> schedulingList = schedulingMapper.selectPSchedulingList(scheduling);

        // 按医生ID分组计算
        java.util.Map<Long, List<PScheduling>> doctorSchedulingMap = new java.util.HashMap<>();
        for (PScheduling s : schedulingList) {
            doctorSchedulingMap.computeIfAbsent(s.getDoctorId(), k -> new java.util.ArrayList<>()).add(s);
        }

        int count = 0;
        for (Long doctorId : doctorSchedulingMap.keySet()) {
            count += calculateWorkloadAndFee(doctorId, statisticsMonth);
        }

        return count;
    }
}