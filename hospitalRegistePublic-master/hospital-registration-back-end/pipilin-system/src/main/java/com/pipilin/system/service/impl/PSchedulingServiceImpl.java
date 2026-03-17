package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IPSchedulingService;

/**
 * 医生排班服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PSchedulingServiceImpl implements IPSchedulingService
{
    @Autowired
    private PSchedulingMapper schedulingMapper;

    @Override
    public List<PScheduling> selectPSchedulingList(PScheduling scheduling)
    {
        return schedulingMapper.selectPSchedulingList(scheduling);
    }

    @Override
    public PScheduling selectPSchedulingById(Long id)
    {
        return schedulingMapper.selectPSchedulingById(id);
    }

    @Override
    public int insertPScheduling(PScheduling scheduling)
    {
        return schedulingMapper.insertPScheduling(scheduling);
    }

    @Override
    public int updatePScheduling(PScheduling scheduling)
    {
        return schedulingMapper.updatePScheduling(scheduling);
    }

    @Override
    public int deletePSchedulingByIds(Long[] ids)
    {
        return schedulingMapper.deletePSchedulingByIds(ids);
    }

    @Override
    public int deletePSchedulingById(Long id)
    {
        return schedulingMapper.deletePSchedulingById(id);
    }
}
