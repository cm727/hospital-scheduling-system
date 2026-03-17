package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PPayMapper;
import com.pipilin.system.domain.PPay;
import com.pipilin.system.service.IPPayService;

/**
 * 充值服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PPayServiceImpl implements IPPayService
{
    @Autowired
    private PPayMapper payMapper;

    @Override
    public List<PPay> selectPPayList(PPay pay)
    {
        return payMapper.selectPPayList(pay);
    }

    @Override
    public PPay selectPPayById(Long id)
    {
        return payMapper.selectPPayById(id);
    }

    @Override
    public int insertPPay(PPay pay)
    {
        return payMapper.insertPPay(pay);
    }

    @Override
    public int updatePPay(PPay pay)
    {
        return payMapper.updatePPay(pay);
    }

    @Override
    public int deletePPayByIds(Long[] ids)
    {
        return payMapper.deletePPayByIds(ids);
    }

    @Override
    public int deletePPayById(Long id)
    {
        return payMapper.deletePPayById(id);
    }

    @Override
    public int updatePPayStatus(PPay pay)
    {
        return payMapper.updatePPayStatus(pay);
    }
}
