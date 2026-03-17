package com.pipilin.system.service.impl;

import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.domain.PDoctor;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.mapper.PDoctorMapper;
import com.pipilin.system.service.IIntelligentSchedulingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * 智能排班服务实现类
 */
@Service
public class IntelligentSchedulingServiceImpl implements IIntelligentSchedulingService {

    @Autowired
    private PDoctorMapper doctorMapper;

    @Autowired
    private PSchedulingMapper schedulingMapper;

    /**
     * 执行智能排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 排班结果
     */
    @Override
    public List<PScheduling> executeIntelligentScheduling(LocalDate startDate, LocalDate endDate) {
        // 获取所有医生
        List<PDoctor> doctors = doctorMapper.selectPDoctorList(null);
        
        // 生成排班计划
        List<PScheduling> schedulingList = new ArrayList<>();
        
        // 遍历日期范围
        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            // 为每个日期生成排班
            List<PScheduling> dailySchedules = generateDailySchedules(currentDate, doctors);
            schedulingList.addAll(dailySchedules);
            
            // 移到下一天
            currentDate = currentDate.plusDays(1);
        }
        
        // 保存排班计划
        for (PScheduling scheduling : schedulingList) {
            schedulingMapper.insertPScheduling(scheduling);
        }
        
        return schedulingList;
    }

    /**
     * 生成每日排班计划
     * @param date 日期
     * @param doctors 医生列表
     * @return 每日排班计划
     */
    private List<PScheduling> generateDailySchedules(LocalDate date, List<PDoctor> doctors) {
        List<PScheduling> dailySchedules = new ArrayList<>();
        
        // 获取星期几
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        
        // 根据星期几调整排班策略
        List<PDoctor> availableDoctors = getAvailableDoctors(doctors, date);
        
        // 生成上午、下午、晚上的排班
        generateSchedulesForTimeSlot(dailySchedules, date, availableDoctors, "上午");
        generateSchedulesForTimeSlot(dailySchedules, date, availableDoctors, "下午");
        
        // 晚上只安排部分科室的医生
        if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
            generateSchedulesForTimeSlot(dailySchedules, date, availableDoctors, "晚上");
        }
        
        return dailySchedules;
    }

    /**
     * 获取可用的医生
     * @param doctors 所有医生
     * @param date 日期
     * @return 可用医生列表
     */
    private List<PDoctor> getAvailableDoctors(List<PDoctor> doctors, LocalDate date) {
        // 这里可以根据医生的排班历史、请假情况等过滤
        // 暂时返回所有医生
        return doctors;
    }

    /**
     * 为特定时间段生成排班
     * @param dailySchedules 每日排班计划
     * @param date 日期
     * @param doctors 可用医生
     * @param timeSlot 时间段（上午、下午、晚上）
     */
    private void generateSchedulesForTimeSlot(List<PScheduling> dailySchedules, LocalDate date, List<PDoctor> doctors, String timeSlot) {
        // 根据科室分组
        List<Long> departments = doctors.stream()
                .map(PDoctor::getDepartment)
                .distinct()
                .collect(Collectors.toList());
        
        // 为每个科室安排医生
        for (Long department : departments) {
            // 获取该科室的医生
            List<PDoctor> departmentDoctors = doctors.stream()
                    .filter(doctor -> department.equals(doctor.getDepartment()))
                    .collect(Collectors.toList());
            
            if (!departmentDoctors.isEmpty()) {
                // 随机选择一名医生
                PDoctor selectedDoctor = selectDoctorForScheduling(departmentDoctors, date, timeSlot);
                
                // 创建排班记录
                PScheduling scheduling = createScheduling(selectedDoctor, date, timeSlot);
                dailySchedules.add(scheduling);
            }
        }
    }

    /**
     * 选择医生进行排班
     * @param doctors 科室医生
     * @param date 日期
     * @param timeSlot 时间段
     * @return 选中的医生
     */
    private PDoctor selectDoctorForScheduling(List<PDoctor> doctors, LocalDate date, String timeSlot) {
        // 简单随机选择
        // 实际应用中可以根据医生的工作负荷、专业特长等因素进行更智能的选择
        Random random = new Random();
        return doctors.get(random.nextInt(doctors.size()));
    }

    /**
     * 创建排班记录
     * @param doctor 医生
     * @param date 日期
     * @param timeSlot 时间段
     * @return 排班记录
     */
    private PScheduling createScheduling(PDoctor doctor, LocalDate date, String timeSlot) {
        PScheduling scheduling = new PScheduling();
        scheduling.setDoctorId(doctor.getId());
        scheduling.setDoctorName(doctor.getName());
        scheduling.setSectionId(doctor.getDepartment());
        scheduling.setSchedulingDate(date.toString());
        scheduling.setSchedulingTime(timeSlot);
        scheduling.setMaxNumber(20); // 默认可预约人数
        scheduling.setCurrentNumber(0);
        scheduling.setStatus("0"); // 正常状态
        
        return scheduling;
    }

    /**
     * 根据科室执行智能排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param department 科室
     * @return 排班结果
     */
    @Override
    public List<PScheduling> executeIntelligentSchedulingByDepartment(LocalDate startDate, LocalDate endDate, String department) {
        // 获取该科室的医生
        PDoctor doctorQuery = new PDoctor();
        doctorQuery.setDepartment(Long.valueOf(department));
        List<PDoctor> doctors = doctorMapper.selectPDoctorList(doctorQuery);
        
        // 生成排班计划
        List<PScheduling> schedulingList = new ArrayList<>();
        
        // 遍历日期范围
        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            // 为每个日期生成排班
            List<PScheduling> dailySchedules = generateDailySchedules(currentDate, doctors);
            schedulingList.addAll(dailySchedules);
            
            // 移到下一天
            currentDate = currentDate.plusDays(1);
        }
        
        // 保存排班计划
        for (PScheduling scheduling : schedulingList) {
            schedulingMapper.insertPScheduling(scheduling);
        }
        
        return schedulingList;
    }

    /**
     * 生成单个医生的排班
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param doctorId 医生ID
     * @return 排班结果
     */
    @Override
    public List<PScheduling> generateDoctorSchedule(LocalDate startDate, LocalDate endDate, Long doctorId) {
        // 获取指定医生
        PDoctor doctor = doctorMapper.selectPDoctorById(doctorId);
        List<PDoctor> doctors = new ArrayList<>();
        if (doctor != null) {
            doctors.add(doctor);
        }
        
        // 生成排班计划
        List<PScheduling> schedulingList = new ArrayList<>();
        
        // 遍历日期范围
        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            // 为每个日期生成排班
            List<PScheduling> dailySchedules = generateDailySchedules(currentDate, doctors);
            schedulingList.addAll(dailySchedules);
            
            // 移到下一天
            currentDate = currentDate.plusDays(1);
        }
        
        // 保存排班计划
        for (PScheduling scheduling : schedulingList) {
            schedulingMapper.insertPScheduling(scheduling);
        }
        
        return schedulingList;
    }

    /**
     * 获取排班统计信息
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计信息
     */
    @Override
    public List<PScheduling> getSchedulingStatistics(LocalDate startDate, LocalDate endDate) {
        // 创建查询对象
        PScheduling schedulingQuery = new PScheduling();
        
        // 生成排班统计信息
        List<PScheduling> statistics = new ArrayList<>();
        
        // 这里可以根据实际需求实现统计逻辑
        // 例如按科室统计排班次数、按时间段统计排班情况等
        // 暂时返回空列表，需要根据实际需求实现
        return statistics;
    }
}
