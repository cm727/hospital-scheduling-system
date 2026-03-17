package com.pipilin.system.domain;

import java.math.BigDecimal;
import com.pipilin.common.core.domain.BaseEntity;

/**
 * 充值实体类
 * 
 * @author 931708230@qq.com
 */
public class PPay extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 充值ID */
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 用户姓名 */
    private String username;

    /** 充值金额 */
    private BigDecimal amount;

    /** 充值方式（0微信支付 1支付宝） */
    private String payType;

    /** 订单号 */
    private String orderNo;

    /** 充值状态（0待支付 1已支付 2已取消） */
    private String status;

    /** 支付时间 */
    private String payTime;

    /** 备注 */
    private String remark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPayTime() {
        return payTime;
    }

    public void setPayTime(String payTime) {
        this.payTime = payTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
