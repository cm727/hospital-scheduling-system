package com.pipilin.web.controller.system;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.annotation.Anonymous;
import com.pipilin.common.core.controller.BaseController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.system.service.IAttendanceStatisticsService;

/**
 * 考勤统计控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/attendanceStatistics")
public class AttendanceStatisticsController extends BaseController
{
    @Autowired
    private IAttendanceStatisticsService attendanceStatisticsService;

    /**
     * 生成全院考勤统计表
     */
    @Anonymous
    @GetMapping("/hospital/{startDate}/{endDate}")
    public AjaxResult generateHospitalReport(@PathVariable String startDate, @PathVariable String endDate)
    {
        List<Map<String, Object>> reportData = attendanceStatisticsService.generateHospitalAttendanceReport(startDate, endDate);
        return AjaxResult.success(reportData);
    }

    /**
     * 生成科室考勤统计表
     */
    @Anonymous
    @GetMapping("/section/{sectionId}/{startDate}/{endDate}")
    public AjaxResult generateSectionReport(@PathVariable Long sectionId, @PathVariable String startDate, @PathVariable String endDate)
    {
        List<Map<String, Object>> reportData = attendanceStatisticsService.generateSectionAttendanceReport(sectionId, startDate, endDate);
        return AjaxResult.success(reportData);
    }

    /**
     * 生成个人考勤统计表
     */
    @Anonymous
    @GetMapping("/personal/{doctorId}/{startDate}/{endDate}")
    public AjaxResult generatePersonalReport(@PathVariable Long doctorId, @PathVariable String startDate, @PathVariable String endDate)
    {
        Map<String, Object> reportData = attendanceStatisticsService.generatePersonalAttendanceReport(doctorId, startDate, endDate);
        return AjaxResult.success(reportData);
    }

    /**
     * 导出考勤统计表
     */
    @Anonymous
    @GetMapping("/export/{startDate}/{endDate}")
    public AjaxResult exportReport(@PathVariable String startDate, @PathVariable String endDate)
    {
        String filePath = attendanceStatisticsService.exportAttendanceReport(startDate, endDate);
        return AjaxResult.success(filePath);
    }
}