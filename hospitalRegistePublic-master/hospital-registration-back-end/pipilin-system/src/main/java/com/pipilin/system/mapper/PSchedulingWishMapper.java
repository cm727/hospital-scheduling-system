package com.pipilin.system.mapper;

import java.util.List;
import com.pipilin.system.domain.PSchedulingWish;

/**
 * 排班意愿Mapper接口
 * 
 * @author 931708230@qq.com
 */
public interface PSchedulingWishMapper
{
    /**
     * 查询排班意愿列表
     * 
     * @param schedulingWish 排班意愿
     * @return 排班意愿集合
     */
    public List<PSchedulingWish> selectPSchedulingWishList(PSchedulingWish schedulingWish);

    /**
     * 根据ID查询排班意愿
     * 
     * @param id 排班意愿ID
     * @return 排班意愿
     */
    public PSchedulingWish selectPSchedulingWishById(Long id);

    /**
     * 新增排班意愿
     * 
     * @param schedulingWish 排班意愿
     * @return 结果
     */
    public int insertPSchedulingWish(PSchedulingWish schedulingWish);

    /**
     * 修改排班意愿
     * 
     * @param schedulingWish 排班意愿
     * @return 结果
     */
    public int updatePSchedulingWish(PSchedulingWish schedulingWish);

    /**
     * 删除排班意愿
     * 
     * @param id 排班意愿ID
     * @return 结果
     */
    public int deletePSchedulingWishById(Long id);

    /**
     * 批量删除排班意愿
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deletePSchedulingWishByIds(Long[] ids);
}
