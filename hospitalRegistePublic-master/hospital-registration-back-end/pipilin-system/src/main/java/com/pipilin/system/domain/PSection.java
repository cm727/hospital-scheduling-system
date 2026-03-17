package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 科室实体类
 * 
 * @author 931708230@qq.com
 */
public class PSection extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 科室ID */
    private Long sectionId;

    /** 科室名称 */
    private String sectionName;

    /** 科室描述 */
    private String sectionDesc;

    /** 状态（0正常 1停用） */
    private String status;

    public Long getSectionId() {
        return sectionId;
    }

    public void setSectionId(Long sectionId) {
        this.sectionId = sectionId;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public String getSectionDesc() {
        return sectionDesc;
    }

    public void setSectionDesc(String sectionDesc) {
        this.sectionDesc = sectionDesc;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
