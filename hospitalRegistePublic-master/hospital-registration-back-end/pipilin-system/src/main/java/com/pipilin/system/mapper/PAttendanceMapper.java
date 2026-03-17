package com.pipilin.system.mapper;

import java.util.List;
import com.pipilin.system.domain.PAttendance;

/**
 * 考勤记录Mapper接口
 * 
 * @author 931708230@qq.com
 */
public interface PAttendanceMapper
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
     * 删除考勤记录
     * 
     * @param id 考勤记录ID
     * @return 结果
     */
    public int deletePAttendanceById(Long id);

    /**
     * 批量删除考勤记录
     * 
     * @param ids 需要删除的考勤记录ID
     * @return 结果
     */
    public int deletePAttendanceByIds(Long[] ids);

    /**
     * 根据排班ID查询考勤记录
     * 
     * @param schedulingId 排班ID
     * @return 考勤记录信息
     */
    public PAttendance selectPAttendanceBySchedulingId(Long schedulingId);
}