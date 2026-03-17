package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PSchedulingWishMapper;
import com.pipilin.system.domain.PSchedulingWish;
import com.pipilin.system.service.IPSchedulingWishService;

/**
 * 排班意愿Service实现
 * 
 * @author 931708230@qq.com
 */
@Service
public class PSchedulingWishServiceImpl implements IPSchedulingWishService
{
    @Autowired
    private PSchedulingWishMapper schedulingWishMapper;

    @Override
    public List<PSchedulingWish> selectPSchedulingWishList(PSchedulingWish schedulingWish)
    {
        return schedulingWishMapper.selectPSchedulingWishList(schedulingWish);
    }

    @Override
    public PSchedulingWish selectPSchedulingWishById(Long id)
    {
        return schedulingWishMapper.selectPSchedulingWishById(id);
    }

    @Override
    public int insertPSchedulingWish(PSchedulingWish schedulingWish)
    {
        schedulingWish.setStatus("0"); // 默认状态为待处理
        return schedulingWishMapper.insertPSchedulingWish(schedulingWish);
    }

    @Override
    public int updatePSchedulingWish(PSchedulingWish schedulingWish)
    {
        return schedulingWishMapper.updatePSchedulingWish(schedulingWish);
    }

    @Override
    public int deletePSchedulingWishById(Long id)
    {
        return schedulingWishMapper.deletePSchedulingWishById(id);
    }

    @Override
    public int deletePSchedulingWishByIds(Long[] ids)
    {
        return schedulingWishMapper.deletePSchedulingWishByIds(ids);
    }

    @Override
    public int handlePSchedulingWish(Long id, String status, String remark)
    {
        PSchedulingWish wish = schedulingWishMapper.selectPSchedulingWishById(id);
        if (wish != null) {
            wish.setStatus(status);
            wish.setRemark(remark);
            return schedulingWishMapper.updatePSchedulingWish(wish);
        }
        return 0;
    }
}
