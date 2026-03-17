package com.pipilin.system.domain;

import java.math.BigDecimal;
import com.pipilin.common.core.domain.BaseEntity;

/**
 * 医生排班实体类
 * 
 * @author 931708230@qq.com
 */
public class PScheduling extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 排班ID */
    private Long id;

    /** 科室ID */
    private Long sectionId;

    /** 科室名称 */
    private String sectionName;

    /** 医生ID */
    private Long doctorId;

    /** 医生姓名 */
    private String doctorName;

    /** 排班日期 */
    private String schedulingDate;

    /** 排班时间段 */
    private String schedulingTime;

    /** 挂号费用 */
    private BigDecimal registrationFee;

    /** 可预约人数 */
    private Integer maxNumber;

    /** 排班类型ID */
    private Long schedulingTypeId;

    /** 排班类型名称 */
    private String schedulingTypeName;

    /** 已预约人数 */
    private Integer currentNumber;

    /** 状态（0正常 1停用） */
    private String status;

    /** 科室特殊配置 */
    private String sectionConfig;

    /** 备注信息 */
    private String remark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getSchedulingDate() {
        return schedulingDate;
    }

    public void setSchedulingDate(String schedulingDate) {
        this.schedulingDate = schedulingDate;
    }

    public String getSchedulingTime() {
        return schedulingTime;
    }

    public void setSchedulingTime(String schedulingTime) {
        this.schedulingTime = schedulingTime;
    }

    public BigDecimal getRegistrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(BigDecimal registrationFee) {
        this.registrationFee = registrationFee;
    }

    public Integer getMaxNumber() {
        return maxNumber;
    }

    public void setMaxNumber(Integer maxNumber) {
        this.maxNumber = maxNumber;
    }

    public Integer getCurrentNumber() {
        return currentNumber;
    }

    public void setCurrentNumber(Integer currentNumber) {
        this.currentNumber = currentNumber;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSectionConfig() {
        return sectionConfig;
    }

    public void setSectionConfig(String sectionConfig) {
        this.sectionConfig = sectionConfig;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
