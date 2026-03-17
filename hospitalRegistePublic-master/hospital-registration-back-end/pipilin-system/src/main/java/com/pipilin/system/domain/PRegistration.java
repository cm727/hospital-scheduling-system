package com.pipilin.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.pipilin.common.core.domain.BaseEntity;

/**
 * 挂号记录实体类
 * 
 * @author 931708230@qq.com
 */
public class PRegistration extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 挂号ID */
    private Long id;

    /** 患者ID */
    private Long patientId;

    /** 用户ID */
    private Long userId;

    /** 患者姓名 */
    private String patientName;

    /** 性别 */
    private String gender;

    /** 年龄 */
    private Integer age;

    /** 身份证号 */
    private String idCard;

    /** 手机号码 */
    private String phone;

    /** 科室ID */
    private Long sectionId;

    /** 科室名称 */
    private String sectionName;

    /** 医生ID */
    private Long doctorId;

    /** 医生姓名 */
    private String doctorName;

    /** 排班ID */
    private Long schedulingId;

    /** 挂号日期 */
    private String registrationDate;

    /** 挂号时间 */
    private String registrationTime;

    /** 挂号费用 */
    private BigDecimal registrationFee;

    /** 状态 */
    private String status;

    /** 支付方式 */
    private String payType;

    /** 支付时间 */
    private Date payTime;

    /** 订单号 */
    private String orderNo;

    /** 备注 */
    private String remark;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Long getSectionId() { return sectionId; }
    public void setSectionId(Long sectionId) { this.sectionId = sectionId; }

    public String getSectionName() { return sectionName; }
    public void setSectionName(String sectionName) { this.sectionName = sectionName; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public Long getSchedulingId() { return schedulingId; }
    public void setSchedulingId(Long schedulingId) { this.schedulingId = schedulingId; }

    public String getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(String registrationDate) { this.registrationDate = registrationDate; }

    public String getRegistrationTime() { return registrationTime; }
    public void setRegistrationTime(String registrationTime) { this.registrationTime = registrationTime; }

    public BigDecimal getRegistrationFee() { return registrationFee; }
    public void setRegistrationFee(BigDecimal registrationFee) { this.registrationFee = registrationFee; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPayType() { return payType; }
    public void setPayType(String payType) { this.payType = payType; }

    public Date getPayTime() { return payTime; }
    public void setPayTime(Date payTime) { this.payTime = payTime; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}