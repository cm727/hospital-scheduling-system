package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PSchedulingType;

/**
 * 排班类型Service接口
 * 
 * @author 931708230@qq.com
 */
public interface IPSchedulingTypeService
{
    /**
     * 查询排班类型列表
     * 
     * @param schedulingType 排班类型
     * @return 排班类型集合
     */
    public List<PSchedulingType> selectPSchedulingTypeList(PSchedulingType schedulingType);

    /**
     * 根据ID查询排班类型
     * 
     * @param id 排班类型ID
     * @return 排班类型
     */
    public PSchedulingType selectPSchedulingTypeById(Long id);

    /**
     * 新增排班类型
     * 
     * @param schedulingType 排班类型
     * @return 结果
     */
    public int insertPSchedulingType(PSchedulingType schedulingType);

    /**
     * 修改排班类型
     * 
     * @param schedulingType 排班类型
     * @return 结果
     */
    public int updatePSchedulingType(PSchedulingType schedulingType);

    /**
     * 删除排班类型
     * 
     * @param id 排班类型ID
     * @return 结果
     */
    public int deletePSchedulingTypeById(Long id);

    /**
     * 批量删除排班类型
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deletePSchedulingTypeByIds(Long[] ids);
}