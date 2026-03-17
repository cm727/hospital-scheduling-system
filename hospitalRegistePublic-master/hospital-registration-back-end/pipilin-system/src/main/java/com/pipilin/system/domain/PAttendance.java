package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 考勤记录实体类
 * 
 * @author 931708230@qq.com
 */
public class PAttendance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 考勤ID */
    private Long id;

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

    /** 考勤日期 */
    private String attendanceDate;

    /** 考勤状态（0正常 1迟到 2早退 3缺勤 4调休） */
    private String status;

    /** 实际到岗时间 */
    private String actualStartTime;

    /** 实际离岗时间 */
    private String actualEndTime;

    /** 备注信息 */
    private String remark;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public String getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(String attendanceDate) { this.attendanceDate = attendanceDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getActualStartTime() { return actualStartTime; }
    public void setActualStartTime(String actualStartTime) { this.actualStartTime = actualStartTime; }

    public String getActualEndTime() { return actualEndTime; }
    public void setActualEndTime(String actualEndTime) { this.actualEndTime = actualEndTime; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}