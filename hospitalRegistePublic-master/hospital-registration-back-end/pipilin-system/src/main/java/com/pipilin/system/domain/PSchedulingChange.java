package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 调班申请实体类
 * 
 * @author 931708230@qq.com
 */
public class PSchedulingChange extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 调班申请ID */
    private Long id;

    /** 申请人ID */
    private Long applicantId;

    /** 申请人姓名 */
    private String applicantName;

    /** 申请人科室ID */
    private Long applicantSectionId;

    /** 申请人科室名称 */
    private String applicantSectionName;

    /** 原排班ID */
    private Long originalSchedulingId;

    /** 原排班日期 */
    private String originalDate;

    /** 原排班类型ID */
    private Long originalSchedulingTypeId;

    /** 原排班类型名称 */
    private String originalSchedulingTypeName;

    /** 调班对象ID */
    private Long targetId;

    /** 调班对象姓名 */
    private String targetName;

    /** 调班对象科室ID */
    private Long targetSectionId;

    /** 调班对象科室名称 */
    private String targetSectionName;

    /** 目标排班ID */
    private Long targetSchedulingId;

    /** 目标排班日期 */
    private String targetDate;

    /** 目标排班类型ID */
    private Long targetSchedulingTypeId;

    /** 目标排班类型名称 */
    private String targetSchedulingTypeName;

    /** 调班原因 */
    private String changeReason;

    /** 状态（0待审批 1已同意 2已拒绝） */
    private String status;

    /** 审批意见 */
    private String approvalRemark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Long applicantId) {
        this.applicantId = applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public Long getApplicantSectionId() {
        return applicantSectionId;
    }

    public void setApplicantSectionId(Long applicantSectionId) {
        this.applicantSectionId = applicantSectionId;
    }

    public String getApplicantSectionName() {
        return applicantSectionName;
    }

    public void setApplicantSectionName(String applicantSectionName) {
        this.applicantSectionName = applicantSectionName;
    }

    public Long getOriginalSchedulingId() {
        return originalSchedulingId;
    }

    public void setOriginalSchedulingId(Long originalSchedulingId) {
        this.originalSchedulingId = originalSchedulingId;
    }

    public String getOriginalDate() {
        return originalDate;
    }

    public void setOriginalDate(String originalDate) {
        this.originalDate = originalDate;
    }

    public Long getOriginalSchedulingTypeId() {
        return originalSchedulingTypeId;
    }

    public void setOriginalSchedulingTypeId(Long originalSchedulingTypeId) {
        this.originalSchedulingTypeId = originalSchedulingTypeId;
    }

    public String getOriginalSchedulingTypeName() {
        return originalSchedulingTypeName;
    }

    public void setOriginalSchedulingTypeName(String originalSchedulingTypeName) {
        this.originalSchedulingTypeName = originalSchedulingTypeName;
    }

    public Long getTargetId() {
        return targetId;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    public Long getTargetSectionId() {
        return targetSectionId;
    }

    public void setTargetSectionId(Long targetSectionId) {
        this.targetSectionId = targetSectionId;
    }

    public String getTargetSectionName() {
        return targetSectionName;
    }

    public void setTargetSectionName(String targetSectionName) {
        this.targetSectionName = targetSectionName;
    }

    public Long getTargetSchedulingId() {
        return targetSchedulingId;
    }

    public void setTargetSchedulingId(Long targetSchedulingId) {
        this.targetSchedulingId = targetSchedulingId;
    }

    public String getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(String targetDate) {
        this.targetDate = targetDate;
    }

    public Long getTargetSchedulingTypeId() {
        return targetSchedulingTypeId;
    }

    public void setTargetSchedulingTypeId(Long targetSchedulingTypeId) {
        this.targetSchedulingTypeId = targetSchedulingTypeId;
    }

    public String getTargetSchedulingTypeName() {
        return targetSchedulingTypeName;
    }

    public void setTargetSchedulingTypeName(String targetSchedulingTypeName) {
        this.targetSchedulingTypeName = targetSchedulingTypeName;
    }

    public String getChangeReason() {
        return changeReason;
    }

    public void setChangeReason(String changeReason) {
        this.changeReason = changeReason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getApprovalRemark() {
        return approvalRemark;
    }

    public void setApprovalRemark(String approvalRemark) {
        this.approvalRemark = approvalRemark;
    }
}
