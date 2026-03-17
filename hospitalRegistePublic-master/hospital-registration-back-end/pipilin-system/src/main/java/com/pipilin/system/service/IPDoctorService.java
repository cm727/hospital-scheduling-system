package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PDoctor;

/**
 * 医生服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPDoctorService
{
    /**
     * 查询医生列表
     * 
     * @param doctor 医生信息
     * @return 医生集合
     */
    public List<PDoctor> selectPDoctorList(PDoctor doctor);

    /**
     * 查询医生信息
     * 
     * @param id 医生ID
     * @return 医生信息
     */
    public PDoctor selectPDoctorById(Long id);

    /**
     * 新增医生
     * 
     * @param doctor 医生信息
     * @return 结果
     */
    public int insertPDoctor(PDoctor doctor);

    /**
     * 修改医生
     * 
     * @param doctor 医生信息
     * @return 结果
     */
    public int updatePDoctor(PDoctor doctor);

    /**
     * 批量删除医生
     * 
     * @param ids 需要删除的医生ID
     * @return 结果
     */
    public int deletePDoctorByIds(Long[] ids);

    /**
     * 删除医生信息
     * 
     * @param id 医生ID
     * @return 结果
     */
    public int deletePDoctorById(Long id);
}
