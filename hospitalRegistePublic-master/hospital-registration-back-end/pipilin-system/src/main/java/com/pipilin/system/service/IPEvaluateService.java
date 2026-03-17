package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PEvaluate;

/**
 * 评价服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPEvaluateService
{
    /**
     * 查询评价列表
     * 
     * @param evaluate 评价信息
     * @return 评价集合
     */
    public List<PEvaluate> selectPEvaluateList(PEvaluate evaluate);

    /**
     * 查询评价信息
     * 
     * @param id 评价ID
     * @return 评价信息
     */
    public PEvaluate selectPEvaluateById(Long id);

    /**
     * 新增评价
     * 
     * @param evaluate 评价信息
     * @return 结果
     */
    public int insertPEvaluate(PEvaluate evaluate);

    /**
     * 修改评价
     * 
     * @param evaluate 评价信息
     * @return 结果
     */
    public int updatePEvaluate(PEvaluate evaluate);

    /**
     * 批量删除评价
     * 
     * @param ids 需要删除的评价ID
     * @return 结果
     */
    public int deletePEvaluateByIds(Long[] ids);

    /**
     * 删除评价信息
     * 
     * @param id 评价ID
     * @return 结果
     */
    public int deletePEvaluateById(Long id);

    /**
     * 修改评价状态
     * 
     * @param evaluate 评价信息
     * @return 结果
     */
    public int updatePEvaluateStatus(PEvaluate evaluate);
}
