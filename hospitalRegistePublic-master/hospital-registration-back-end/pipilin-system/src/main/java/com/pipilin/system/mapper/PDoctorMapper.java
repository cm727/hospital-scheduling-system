package com.pipilin.system.mapper;

import java.util.List;
import com.pipilin.system.domain.PDoctor;

/**
 * 医生Mapper接口
 * 
 * @author 931708230@qq.com
 */
public interface PDoctorMapper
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
     * 删除医生
     * 
     * @param id 医生ID
     * @return 结果
     */
    public int deletePDoctorById(Long id);

    /**
     * 批量删除医生
     * 
     * @param ids 需要删除的医生ID
     * @return 结果
     */
    public int deletePDoctorByIds(Long[] ids);
}
