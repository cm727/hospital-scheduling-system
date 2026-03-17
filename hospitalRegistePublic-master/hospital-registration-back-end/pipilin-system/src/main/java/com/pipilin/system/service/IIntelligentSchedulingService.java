package com.pipilin.system.service;

import com.pipilin.system.domain.PScheduling;
import java.time.LocalDate;
import java.util.List;

/**
 * 智能排班服务接口
 */
public interface IIntelligentSchedulingService {

    /**
     * 执行智能排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 排班结果
     */
    List<PScheduling> executeIntelligentScheduling(LocalDate startDate, LocalDate endDate);

    /**
     * 根据科室执行智能排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param department 科室
     * @return 排班结果
     */
    List<PScheduling> executeIntelligentSchedulingByDepartment(LocalDate startDate, LocalDate endDate, String department);

    /**
     * 生成单个医生的排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param doctorId 医生ID
     * @return 排班结果
     */
    List<PScheduling> generateDoctorSchedule(LocalDate startDate, LocalDate endDate, Long doctorId);

    /**
     * 获取排班统计信息
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计信息
     */
    List<PScheduling> getSchedulingStatistics(LocalDate startDate, LocalDate endDate);
}
