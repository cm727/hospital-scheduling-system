package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PPay;

/**
 * 充值服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPPayService
{
    /**
     * 查询充值记录列表
     * 
     * @param pay 充值信息
     * @return 充值记录集合
     */
    public List<PPay> selectPPayList(PPay pay);

    /**
     * 查询充值记录信息
     * 
     * @param id 充值记录ID
     * @return 充值记录信息
     */
    public PPay selectPPayById(Long id);

    /**
     * 新增充值记录
     * 
     * @param pay 充值信息
     * @return 结果
     */
    public int insertPPay(PPay pay);

    /**
     * 修改充值记录
     * 
     * @param pay 充值信息
     * @return 结果
     */
    public int updatePPay(PPay pay);

    /**
     * 批量删除充值记录
     * 
     * @param ids 需要删除的充值记录ID
     * @return 结果
     */
    public int deletePPayByIds(Long[] ids);

    /**
     * 删除充值记录信息
     * 
     * @param id 充值记录ID
     * @return 结果
     */
    public int deletePPayById(Long id);

    /**
     * 修改充值状态
     * 
     * @param pay 充值信息
     * @return 结果
     */
    public int updatePPayStatus(PPay pay);
}
