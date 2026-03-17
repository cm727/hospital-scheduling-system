package com.pipilin.system.domain;

import com.pipilin.common.core.domain.BaseEntity;

/**
 * 医生实体类
 * 
 * @author 931708230@qq.com
 */
public class PDoctor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 医生ID */
    private Long id;

    /** 医生姓名 */
    private String name;

    /** 科室 */
    private Long department;

    /** 职称 */
    private String title;

    /** 手机号 */
    private String phone;

    /** 邮箱 */
    private String email;

    /** 专长 */
    private String specialty;

    /** 状态（1在岗 0离岗） */
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getDepartment() {
        return department;
    }

    public void setDepartment(Long department) {
        this.department = department;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
