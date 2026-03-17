package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 排班意愿实体类
 * 
 * @author 931708230@qq.com
 */
public class PSchedulingWish extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 排班意愿ID */
    private Long id;

    /** 医生ID */
    private Long doctorId;

    /** 医生姓名 */
    private String doctorName;

    /** 科室ID */
    private Long sectionId;

    /** 科室名称 */
    private String sectionName;

    /** 期望日期 */
    private String wishDate;

    /** 期望排班类型ID */
    private Long schedulingTypeId;

    /** 期望排班类型名称 */
    private String schedulingTypeName;

    /** 意愿类型（0希望上班 1希望休息） */
    private String wishType;

    /** 备注信息 */
    private String remark;

    /** 状态（0待处理 1已确认 2已拒绝） */
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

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

    public String getWishDate() {
        return wishDate;
    }

    public void setWishDate(String wishDate) {
        this.wishDate = wishDate;
    }

    public Long getSchedulingTypeId() {
        return schedulingTypeId;
    }

    public void setSchedulingTypeId(Long schedulingTypeId) {
        this.schedulingTypeId = schedulingTypeId;
    }

    public String getSchedulingTypeName() {
        return schedulingTypeName;
    }

    public void setSchedulingTypeName(String schedulingTypeName) {
        this.schedulingTypeName = schedulingTypeName;
    }

    public String getWishType() {
        return wishType;
    }

    public void setWishType(String wishType) {
        this.wishType = wishType;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
