package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 收藏对象 p_collect
 *
 * @author 931708230@qq.com
 */
public class PCollect extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 收藏ID */
    private Long collectId;

    /** 用户ID */
    private Long userId;

    /** 医生ID */
    private Long doctorId;

    /** 状态（0正常 1停用） */
    private String status;

    public void setCollectId(Long collectId)
    {
        this.collectId = collectId;
    }

    public Long getCollectId()
    {
        return collectId;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setDoctorId(Long doctorId)
    {
        this.doctorId = doctorId;
    }

    public Long getDoctorId()
    {
        return doctorId;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }
}