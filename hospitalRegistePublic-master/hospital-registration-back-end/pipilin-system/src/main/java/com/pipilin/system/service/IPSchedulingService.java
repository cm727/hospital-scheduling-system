package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PScheduling;

/**
 * 医生排班服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPSchedulingService
{
    /**
     * 查询排班列表
     * 
     * @param scheduling 排班信息
     * @return 排班集合
     */
    public List<PScheduling> selectPSchedulingList(PScheduling scheduling);

    /**
     * 查询排班信息
     * 
     * @param id 排班ID
     * @return 排班信息
     */
    public PScheduling selectPSchedulingById(Long id);

    /**
     * 新增排班
     * 
     * @param scheduling 排班信息
     * @return 结果
     */
    public int insertPScheduling(PScheduling scheduling);

    /**
     * 修改排班
     * 
     * @param scheduling 排班信息
     * @return 结果
     */
    public int updatePScheduling(PScheduling scheduling);

    /**
     * 批量删除排班
     * 
     * @param ids 需要删除的排班ID
     * @return 结果
     */
    public int deletePSchedulingByIds(Long[] ids);

    /**
     * 删除排班信息
     * 
     * @param id 排班ID
     * @return 结果
     */
    public int deletePSchedulingById(Long id);
}
