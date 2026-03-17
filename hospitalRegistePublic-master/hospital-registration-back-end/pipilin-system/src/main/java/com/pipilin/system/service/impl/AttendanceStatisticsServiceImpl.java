package com.pipilin.system.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PAttendanceMapper;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.domain.PAttendance;
import com.pipilin.system.service.IAttendanceStatisticsService;

/**
 * 考勤统计服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class AttendanceStatisticsServiceImpl implements IAttendanceStatisticsService
{
    @Autowired
    private PAttendanceMapper attendanceMapper;

    @Autowired
    private PSchedulingMapper schedulingMapper;

    @Override
    public List<Map<String, Object>> generateHospitalAttendanceReport(String startDate, String endDate)
    {
        // 查询指定日期范围内的所有考勤记录
        PAttendance attendance = new PAttendance();
        // 这里需要根据实际的日期字段进行查询，暂时使用attendanceDate
        // 实际实现中可能需要修改Mapper方法支持日期范围查询
        List<PAttendance> attendanceList = attendanceMapper.selectPAttendanceList(attendance);

        // 按科室和医生分组统计
        Map<String, Map<String, Object>> statisticsMap = new HashMap<>();

        for (PAttendance a : attendanceList) {
            String key = a.getSectionId() + "-" + a.getDoctorId();
            if (!statisticsMap.containsKey(key)) {
                Map<String, Object> doctorStats = new HashMap<>();
                doctorStats.put("sectionId", a.getSectionId());
                doctorStats.put("sectionName", a.getSectionName());
                doctorStats.put("doctorId", a.getDoctorId());
                doctorStats.put("doctorName", a.getDoctorName());
                doctorStats.put("totalDays", 0);
                doctorStats.put("normalDays", 0);
                doctorStats.put("lateDays", 0);
                doctorStats.put("earlyLeaveDays", 0);
                doctorStats.put("absentDays", 0);
                doctorStats.put("restDays", 0);
                statisticsMap.put(key, doctorStats);
            }

            Map<String, Object> stats = statisticsMap.get(key);
            stats.put("totalDays", (int) stats.get("totalDays") + 1);

            switch (a.getStatus()) {
                case "0":
                    stats.put("normalDays", (int) stats.get("normalDays") + 1);
                    break;
                case "1":
                    stats.put("lateDays", (int) stats.get("lateDays") + 1);
                    break;
                case "2":
                    stats.put("earlyLeaveDays", (int) stats.get("earlyLeaveDays") + 1);
                    break;
                case "3":
                    stats.put("absentDays", (int) stats.get("absentDays") + 1);
                    break;
                case "4":
                    stats.put("restDays", (int) stats.get("restDays") + 1);
                    break;
            }
        }

        return new ArrayList<>(statisticsMap.values());
    }

    @Override
    public List<Map<String, Object>> generateSectionAttendanceReport(Long sectionId, String startDate, String endDate)
    {
        // 查询指定科室和日期范围内的考勤记录
        PAttendance attendance = new PAttendance();
        attendance.setSectionId(sectionId);
        List<PAttendance> attendanceList = attendanceMapper.selectPAttendanceList(attendance);

        // 按医生分组统计
        Map<String, Map<String, Object>> statisticsMap = new HashMap<>();

        for (PAttendance a : attendanceList) {
            String key = a.getDoctorId().toString();
            if (!statisticsMap.containsKey(key)) {
                Map<String, Object> doctorStats = new HashMap<>();
                doctorStats.put("doctorId", a.getDoctorId());
                doctorStats.put("doctorName", a.getDoctorName());
                doctorStats.put("totalDays", 0);
                doctorStats.put("normalDays", 0);
                doctorStats.put("lateDays", 0);
                doctorStats.put("earlyLeaveDays", 0);
                doctorStats.put("absentDays", 0);
                doctorStats.put("restDays", 0);
                statisticsMap.put(key, doctorStats);
            }

            Map<String, Object> stats = statisticsMap.get(key);
            stats.put("totalDays", (int) stats.get("totalDays") + 1);

            switch (a.getStatus()) {
                case "0":
                    stats.put("normalDays", (int) stats.get("normalDays") + 1);
                    break;
                case "1":
                    stats.put("lateDays", (int) stats.get("lateDays") + 1);
                    break;
                case "2":
                    stats.put("earlyLeaveDays", (int) stats.get("earlyLeaveDays") + 1);
                    break;
                case "3":
                    stats.put("absentDays", (int) stats.get("absentDays") + 1);
                    break;
                case "4":
                    stats.put("restDays", (int) stats.get("restDays") + 1);
                    break;
            }
        }

        return new ArrayList<>(statisticsMap.values());
    }

    @Override
    public Map<String, Object> generatePersonalAttendanceReport(Long doctorId, String startDate, String endDate)
    {
        // 查询指定医生和日期范围内的考勤记录
        PAttendance attendance = new PAttendance();
        attendance.setDoctorId(doctorId);
        List<PAttendance> attendanceList = attendanceMapper.selectPAttendanceList(attendance);

        Map<String, Object> stats = new HashMap<>();
        stats.put("doctorId", doctorId);
        stats.put("totalDays", 0);
        stats.put("normalDays", 0);
        stats.put("lateDays", 0);
        stats.put("earlyLeaveDays", 0);
        stats.put("absentDays", 0);
        stats.put("restDays", 0);
        stats.put("attendanceDetails", new ArrayList<>());

        for (PAttendance a : attendanceList) {
            stats.put("doctorName", a.getDoctorName());
            stats.put("sectionName", a.getSectionName());
            stats.put("totalDays", (int) stats.get("totalDays") + 1);

            switch (a.getStatus()) {
                case "0":
                    stats.put("normalDays", (int) stats.get("normalDays") + 1);
                    break;
                case "1":
                    stats.put("lateDays", (int) stats.get("lateDays") + 1);
                    break;
                case "2":
                    stats.put("earlyLeaveDays", (int) stats.get("earlyLeaveDays") + 1);
                    break;
                case "3":
                    stats.put("absentDays", (int) stats.get("absentDays") + 1);
                    break;
                case "4":
                    stats.put("restDays", (int) stats.get("restDays") + 1);
                    break;
            }

            // 添加详细记录
            Map<String, Object> detail = new HashMap<>();
            detail.put("date", a.getAttendanceDate());
            detail.put("status", a.getStatus());
            detail.put("actualStartTime", a.getActualStartTime());
            detail.put("actualEndTime", a.getActualEndTime());
            detail.put("remark", a.getRemark());
            ((List<Map<String, Object>>) stats.get("attendanceDetails")).add(detail);
        }

        return stats;
    }

    @Override
    public String exportAttendanceReport(String startDate, String endDate)
    {
        // 生成考勤统计数据
        List<Map<String, Object>> reportData = generateHospitalAttendanceReport(startDate, endDate);

        // 这里可以实现Excel导出逻辑
        // 暂时返回一个模拟的文件路径
        return "/tmp/attendance_report_" + startDate + "_" + endDate + ".xlsx";
    }
}