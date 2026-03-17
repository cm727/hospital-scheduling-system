package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PWorkload;

/**
 * 工作量统计服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPWorkloadService
{
    /**
     * 查询工作量统计列表
     * 
     * @param workload 工作量统计信息
     * @return 工作量统计集合
     */
    public List<PWorkload> selectPWorkloadList(PWorkload workload);

    /**
     * 查询工作量统计信息
     * 
     * @param id 工作量统计ID
     * @return 工作量统计信息
     */
    public PWorkload selectPWorkloadById(Long id);

    /**
     * 新增工作量统计
     * 
     * @param workload 工作量统计信息
     * @return 结果
     */
    public int insertPWorkload(PWorkload workload);

    /**
     * 修改工作量统计
     * 
     * @param workload 工作量统计信息
     * @return 结果
     */
    public int updatePWorkload(PWorkload workload);

    /**
     * 批量删除工作量统计
     * 
     * @param ids 需要删除的工作量统计ID
     * @return 结果
     */
    public int deletePWorkloadByIds(Long[] ids);

    /**
     * 删除工作量统计信息
     * 
     * @param id 工作量统计ID
     * @return 结果
     */
    public int deletePWorkloadById(Long id);

    /**
     * 根据医生ID和月份查询工作量统计
     * 
     * @param doctorId 医生ID
     * @param statisticsMonth 统计月份
     * @return 工作量统计信息
     */
    public PWorkload selectPWorkloadByDoctorIdAndMonth(Long doctorId, String statisticsMonth);

    /**
     * 计算医生工作量和夜班费
     * 
     * @param doctorId 医生ID
     * @param statisticsMonth 统计月份
     * @return 结果
     */
    public int calculateWorkloadAndFee(Long doctorId, String statisticsMonth);

    /**
     * 批量计算科室工作量和夜班费
     * 
     * @param sectionId 科室ID
     * @param statisticsMonth 统计月份
     * @return 结果
     */
    public int batchCalculateSectionWorkload(Long sectionId, String statisticsMonth);

    /**
     * 计算全院工作量和夜班费
     * 
     * @param statisticsMonth 统计月份
     * @return 结果
     */
    public int calculateHospitalWorkload(String statisticsMonth);
}