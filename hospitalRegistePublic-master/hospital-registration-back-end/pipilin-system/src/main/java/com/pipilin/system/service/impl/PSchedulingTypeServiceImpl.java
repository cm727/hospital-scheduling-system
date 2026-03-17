package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.domain.PSchedulingType;
import com.pipilin.system.mapper.PSchedulingTypeMapper;
import com.pipilin.system.service.IPSchedulingTypeService;

/**
 * 排班类型Service实现
 * 
 * @author 931708230@qq.com
 */
@Service
public class PSchedulingTypeServiceImpl implements IPSchedulingTypeService
{
    @Autowired
    private PSchedulingTypeMapper schedulingTypeMapper;

    @Override
    public List<PSchedulingType> selectPSchedulingTypeList(PSchedulingType schedulingType)
    {
        return schedulingTypeMapper.selectPSchedulingTypeList(schedulingType);
    }

    @Override
    public PSchedulingType selectPSchedulingTypeById(Long id)
    {
        return schedulingTypeMapper.selectPSchedulingTypeById(id);
    }

    @Override
    public int insertPSchedulingType(PSchedulingType schedulingType)
    {
        return schedulingTypeMapper.insertPSchedulingType(schedulingType);
    }

    @Override
    public int updatePSchedulingType(PSchedulingType schedulingType)
    {
        return schedulingTypeMapper.updatePSchedulingType(schedulingType);
    }

    @Override
    public int deletePSchedulingTypeById(Long id)
    {
        return schedulingTypeMapper.deletePSchedulingTypeById(id);
    }

    @Override
    public int deletePSchedulingTypeByIds(Long[] ids)
    {
        return schedulingTypeMapper.deletePSchedulingTypeByIds(ids);
    }
}