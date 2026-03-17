package com.pipilin.system.domain;

import java.math.BigDecimal;
import com.pipilin.common.core.domain.BaseEntity;

/**
 * 工作量统计实体类
 * 
 * @author 931708230@qq.com
 */
public class PWorkload extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 工作量ID */
    private Long id;

    /** 科室ID */
    private Long sectionId;

    /** 科室名称 */
    private String sectionName;

    /** 医生ID */
    private Long doctorId;

    /** 医生姓名 */
    private String doctorName;

    /** 统计月份 */
    private String statisticsMonth;

    /** 总工作量 */
    private Integer totalWorkload;

    /** 夜班次数 */
    private Integer nightShiftCount;

    /** 夜班费 */
    private BigDecimal nightShiftFee;

    /** 总费用 */
    private BigDecimal totalFee;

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

    public String getStatisticsMonth() { return statisticsMonth; }
    public void setStatisticsMonth(String statisticsMonth) { this.statisticsMonth = statisticsMonth; }

    public Integer getTotalWorkload() { return totalWorkload; }
    public void setTotalWorkload(Integer totalWorkload) { this.totalWorkload = totalWorkload; }

    public Integer getNightShiftCount() { return nightShiftCount; }
    public void setNightShiftCount(Integer nightShiftCount) { this.nightShiftCount = nightShiftCount; }

    public BigDecimal getNightShiftFee() { return nightShiftFee; }
    public void setNightShiftFee(BigDecimal nightShiftFee) { this.nightShiftFee = nightShiftFee; }

    public BigDecimal getTotalFee() { return totalFee; }
    public void setTotalFee(BigDecimal totalFee) { this.totalFee = totalFee; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}