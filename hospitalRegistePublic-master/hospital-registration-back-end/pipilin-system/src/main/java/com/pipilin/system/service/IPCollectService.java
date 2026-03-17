package com.pipilin.system.service;

import com.pipilin.system.domain.PCollect;
import java.util.List;

/**
 * 收藏Service接口
 *
 * @author 931708230@qq.com
 */
public interface IPCollectService
{
    /**
     * 查询收藏列表
     *
     * @param pCollect 收藏
     * @return 收藏集合
     */
    public List<PCollect> selectPCollectList(PCollect pCollect);

    /**
     * 查询收藏
     *
     * @param collectId 收藏ID
     * @return 收藏
     */
    public PCollect selectPCollectById(Long collectId);

    /**
     * 新增收藏
     *
     * @param pCollect 收藏
     * @return 结果
     */
    public int insertPCollect(PCollect pCollect);

    /**
     * 修改收藏
     *
     * @param pCollect 收藏
     * @return 结果
     */
    public int updatePCollect(PCollect pCollect);

    /**
     * 删除收藏
     *
     * @param collectId 收藏ID
     * @return 结果
     */
    public int deletePCollectById(Long collectId);

    /**
     * 批量删除收藏
     *
     * @param collectIds 需要删除的收藏ID
     * @return 结果
     */
    public int deletePCollectByIds(Long[] collectIds);
}