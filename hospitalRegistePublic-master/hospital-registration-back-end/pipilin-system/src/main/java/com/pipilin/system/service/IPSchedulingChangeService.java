package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PSchedulingChange;

/**
 * 调班申请Service接口
 * 
 * @author 931708230@qq.com
 */
public interface IPSchedulingChangeService
{
    /**
     * 查询调班申请列表
     * 
     * @param schedulingChange 调班申请
     * @return 调班申请集合
     */
    public List<PSchedulingChange> selectPSchedulingChangeList(PSchedulingChange schedulingChange);

    /**
     * 根据ID查询调班申请
     * 
     * @param id 调班申请ID
     * @return 调班申请
     */
    public PSchedulingChange selectPSchedulingChangeById(Long id);

    /**
     * 新增调班申请
     * 
     * @param schedulingChange 调班申请
     * @return 结果
     */
    public int insertPSchedulingChange(PSchedulingChange schedulingChange);

    /**
     * 修改调班申请
     * 
     * @param schedulingChange 调班申请
     * @return 结果
     */
    public int updatePSchedulingChange(PSchedulingChange schedulingChange);

    /**
     * 删除调班申请
     * 
     * @param id 调班申请ID
     * @return 结果
     */
    public int deletePSchedulingChangeById(Long id);

    /**
     * 批量删除调班申请
     * 
     * @param ids 需要删除的调班申请ID
     * @return 结果
     */
    public int deletePSchedulingChangeByIds(Long[] ids);

    /**
     * 审批调班申请
     * 
     * @param id 调班申请ID
     * @param status 审批状态
     * @param approvalRemark 审批意见
     * @return 结果
     */
    public int approvePSchedulingChange(Long id, String status, String approvalRemark);

    /**
     * 执行调班操作
     * 
     * @param changeId 调班申请ID
     * @return 结果
     */
    public int executeSchedulingChange(Long changeId);
}
