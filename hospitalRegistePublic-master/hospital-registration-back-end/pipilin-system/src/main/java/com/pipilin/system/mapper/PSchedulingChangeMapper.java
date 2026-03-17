package com.pipilin.system.mapper;

import java.util.List;
import com.pipilin.system.domain.PSchedulingChange;

/**
 * 调班申请Mapper接口
 * 
 * @author 931708230@qq.com
 */
public interface PSchedulingChangeMapper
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
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deletePSchedulingChangeByIds(Long[] ids);
}
