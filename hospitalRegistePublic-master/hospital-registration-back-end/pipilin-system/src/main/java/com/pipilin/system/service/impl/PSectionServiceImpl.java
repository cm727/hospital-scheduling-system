package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PSectionMapper;
import com.pipilin.system.domain.PSection;
import com.pipilin.system.service.IPSectionService;

/**
 * 科室服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PSectionServiceImpl implements IPSectionService
{
    @Autowired
    private PSectionMapper sectionMapper;

    @Override
    public List<PSection> selectPSectionList(PSection section)
    {
        return sectionMapper.selectPSectionList(section);
    }

    @Override
    public PSection selectPSectionById(Long id)
    {
        return sectionMapper.selectPSectionById(id);
    }

    @Override
    public int insertPSection(PSection section)
    {
        return sectionMapper.insertPSection(section);
    }

    @Override
    public int updatePSection(PSection section)
    {
        return sectionMapper.updatePSection(section);
    }

    @Override
    public int deletePSectionByIds(Long[] ids)
    {
        return sectionMapper.deletePSectionByIds(ids);
    }

    @Override
    public int deletePSectionById(Long id)
    {
        return sectionMapper.deletePSectionById(id);
    }
}
