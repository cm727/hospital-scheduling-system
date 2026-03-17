package com.pipilin.system.service.impl;

import com.pipilin.system.domain.PCollect;
import com.pipilin.system.mapper.PCollectMapper;
import com.pipilin.system.service.IPCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收藏Service业务层处理
 *
 * @author 931708230@qq.com
 */
@Service
public class PCollectServiceImpl implements IPCollectService
{
    @Autowired
    private PCollectMapper pCollectMapper;

    /**
     * 查询收藏列表
     *
     * @param pCollect 收藏
     * @return 收藏集合
     */
    @Override
    public List<PCollect> selectPCollectList(PCollect pCollect)
    {
        return pCollectMapper.selectPCollectList(pCollect);
    }

    /**
     * 查询收藏
     *
     * @param collectId 收藏ID
     * @return 收藏
     */
    @Override
    public PCollect selectPCollectById(Long collectId)
    {
        return pCollectMapper.selectPCollectById(collectId);
    }

    /**
     * 新增收藏
     *
     * @param pCollect 收藏
     * @return 结果
     */
    @Override
    public int insertPCollect(PCollect pCollect)
    {
        return pCollectMapper.insertPCollect(pCollect);
    }

    /**
     * 修改收藏
     *
     * @param pCollect 收藏
     * @return 结果
     */
    @Override
    public int updatePCollect(PCollect pCollect)
    {
        return pCollectMapper.updatePCollect(pCollect);
    }

    /**
     * 删除收藏
     *
     * @param collectId 收藏ID
     * @return 结果
     */
    @Override
    public int deletePCollectById(Long collectId)
    {
        return pCollectMapper.deletePCollectById(collectId);
    }

    /**
     * 批量删除收藏
     *
     * @param collectIds 需要删除的收藏ID
     * @return 结果
     */
    @Override
    public int deletePCollectByIds(Long[] collectIds)
    {
        return pCollectMapper.deletePCollectByIds(collectIds);
    }
}