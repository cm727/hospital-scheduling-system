package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 排班类型实体类
 * 
 * @author 931708230@qq.com
 */
public class PSchedulingType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 排班类型ID */
    private Long id;

    /** 排班类型名称 */
    private String typeName;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

    /** 描述 */
    private String description;

    /** 状态（0正常 1停用） */
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}