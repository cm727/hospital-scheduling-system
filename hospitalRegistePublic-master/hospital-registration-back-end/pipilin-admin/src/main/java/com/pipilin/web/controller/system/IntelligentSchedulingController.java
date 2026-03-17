package com.pipilin.web.controller.system;

import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IIntelligentSchedulingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 智能排班控制器
 */
@RestController
@RequestMapping("/system/scheduling/intelligent")
public class IntelligentSchedulingController {

    @Autowired
    private IIntelligentSchedulingService intelligentSchedulingService;

    /**
     * 为所有科室执行智能排班
     * @param schedulingRequest 排班请求参数
     * @return 排班结果
     */
    @PostMapping
    public AjaxResult executeIntelligentScheduling(@RequestBody SchedulingRequest schedulingRequest) {
        try {
            LocalDate start = LocalDate.parse(schedulingRequest.getStartDate());
            LocalDate end = LocalDate.parse(schedulingRequest.getEndDate());
            List<PScheduling> result = intelligentSchedulingService.executeIntelligentScheduling(start, end);
            return AjaxResult.success("智能排班执行成功", result);
        } catch (Exception e) {
            return AjaxResult.error("智能排班执行失败: " + e.getMessage());
        }
    }

    /**
     * 为特定科室执行智能排班
     * @param schedulingRequest 排班请求参数
     * @return 排班结果
     */
    @PostMapping("/department")
    public AjaxResult executeIntelligentSchedulingByDepartment(@RequestBody SchedulingRequest schedulingRequest) {
        try {
            LocalDate start = LocalDate.parse(schedulingRequest.getStartDate());
            LocalDate end = LocalDate.parse(schedulingRequest.getEndDate());
            List<PScheduling> result = intelligentSchedulingService.executeIntelligentSchedulingByDepartment(start, end, schedulingRequest.getDepartment());
            return AjaxResult.success("智能排班执行成功", result);
        } catch (Exception e) {
            return AjaxResult.error("智能排班执行失败: " + e.getMessage());
        }
    }

    /**
     * 为单个医生执行智能排班
     * @param doctorId 医生ID
     * @param schedulingRequest 排班请求参数
     * @return 排班结果
     */
    @PostMapping("/doctor/{doctorId}")
    public AjaxResult generateDoctorSchedule(@PathVariable Long doctorId, @RequestBody SchedulingRequest schedulingRequest) {
        try {
            LocalDate start = LocalDate.parse(schedulingRequest.getStartDate());
            LocalDate end = LocalDate.parse(schedulingRequest.getEndDate());
            List<PScheduling> result = intelligentSchedulingService.generateDoctorSchedule(start, end, doctorId);
            return AjaxResult.success("智能排班执行成功", result);
        } catch (Exception e) {
            return AjaxResult.error("智能排班执行失败: " + e.getMessage());
        }
    }

    /**
     * 排班请求参数
     */
    static class SchedulingRequest {
        private String startDate;
        private String endDate;
        private String department;
        private String doctorId;

        public String getStartDate() {
            return startDate;
        }

        public void setStartDate(String startDate) {
            this.startDate = startDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getDoctorId() {
            return doctorId;
        }

        public void setDoctorId(String doctorId) {
            this.doctorId = doctorId;
        }
    }

    /**
     * 获取排班统计信息
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计信息
     */
    @GetMapping("/statistics")
    public AjaxResult getSchedulingStatistics(@RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<PScheduling> result = intelligentSchedulingService.getSchedulingStatistics(start, end);
            return AjaxResult.success("获取排班统计信息成功", result);
        } catch (Exception e) {
            return AjaxResult.error("获取排班统计信息失败: " + e.getMessage());
        }
    }
}
