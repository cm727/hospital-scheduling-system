package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PEvaluateMapper;
import com.pipilin.system.domain.PEvaluate;
import com.pipilin.system.service.IPEvaluateService;

/**
 * 评价服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PEvaluateServiceImpl implements IPEvaluateService
{
    @Autowired
    private PEvaluateMapper evaluateMapper;

    @Override
    public List<PEvaluate> selectPEvaluateList(PEvaluate evaluate)
    {
        return evaluateMapper.selectPEvaluateList(evaluate);
    }

    @Override
    public PEvaluate selectPEvaluateById(Long id)
    {
        return evaluateMapper.selectPEvaluateById(id);
    }

    @Override
    public int insertPEvaluate(PEvaluate evaluate)
    {
        return evaluateMapper.insertPEvaluate(evaluate);
    }

    @Override
    public int updatePEvaluate(PEvaluate evaluate)
    {
        return evaluateMapper.updatePEvaluate(evaluate);
    }

    @Override
    public int deletePEvaluateByIds(Long[] ids)
    {
        return evaluateMapper.deletePEvaluateByIds(ids);
    }

    @Override
    public int deletePEvaluateById(Long id)
    {
        return evaluateMapper.deletePEvaluateById(id);
    }

    @Override
    public int updatePEvaluateStatus(PEvaluate evaluate)
    {
        return evaluateMapper.updatePEvaluateStatus(evaluate);
    }
}
