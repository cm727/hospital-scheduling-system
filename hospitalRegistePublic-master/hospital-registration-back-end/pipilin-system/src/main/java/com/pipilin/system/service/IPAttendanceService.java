package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PAttendance;

/**
 * 考勤记录服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPAttendanceService
{
    /**
     * 查询考勤记录列表
     * 
     * @param attendance 考勤记录信息
     * @return 考勤记录集合
     */
    public List<PAttendance> selectPAttendanceList(PAttendance attendance);

    /**
     * 查询考勤记录信息
     * 
     * @param id 考勤记录ID
     * @return 考勤记录信息
     */
    public PAttendance selectPAttendanceById(Long id);

    /**
     * 新增考勤记录
     * 
     * @param attendance 考勤记录信息
     * @return 结果
     */
    public int insertPAttendance(PAttendance attendance);

    /**
     * 修改考勤记录
     * 
     * @param attendance 考勤记录信息
     * @return 结果
     */
    public int updatePAttendance(PAttendance attendance);

    /**
     * 批量删除考勤记录
     * 
     * @param ids 需要删除的考勤记录ID
     * @return 结果
     */
    public int deletePAttendanceByIds(Long[] ids);

    /**
     * 删除考勤记录信息
     * 
     * @param id 考勤记录ID
     * @return 结果
     */
    public int deletePAttendanceById(Long id);

    /**
     * 根据排班ID查询考勤记录
     * 
     * @param schedulingId 排班ID
     * @return 考勤记录信息
     */
    public PAttendance selectPAttendanceBySchedulingId(Long schedulingId);

    /**
     * 自动生成考勤记录
     * 
     * @param date 日期
     * @return 结果
     */
    public int autoGenerateAttendance(String date);

    /**
     * 批量更新考勤状态
     * 
     * @param attendanceList 考勤记录列表
     * @return 结果
     */
    public int batchUpdateAttendanceStatus(List<PAttendance> attendanceList);
}