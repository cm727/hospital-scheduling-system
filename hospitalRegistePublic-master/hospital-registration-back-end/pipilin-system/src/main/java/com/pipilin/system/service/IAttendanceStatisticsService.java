package com.pipilin.system.service;

import java.util.Map;
import java.util.List;

/**
 * 考勤统计服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IAttendanceStatisticsService
{
    /**
     * 生成全院考勤统计表
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 考勤统计数据
     */
    public List<Map<String, Object>> generateHospitalAttendanceReport(String startDate, String endDate);

    /**
     * 生成科室考勤统计表
     * 
     * @param sectionId 科室ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 考勤统计数据
     */
    public List<Map<String, Object>> generateSectionAttendanceReport(Long sectionId, String startDate, String endDate);

    /**
     * 生成个人考勤统计表
     * 
     * @param doctorId 医生ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 考勤统计数据
     */
    public Map<String, Object> generatePersonalAttendanceReport(Long doctorId, String startDate, String endDate);

    /**
     * 导出考勤统计表为Excel
     * 
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return Excel文件路径
     */
    public String exportAttendanceReport(String startDate, String endDate);
}