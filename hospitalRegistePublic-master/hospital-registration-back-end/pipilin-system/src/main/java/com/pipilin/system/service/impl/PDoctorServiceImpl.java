package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.domain.PDoctor;
import com.pipilin.system.mapper.PDoctorMapper;
import com.pipilin.system.service.IPDoctorService;

/**
 * 医生服务实现类
 * 
 * @author 931708230@qq.com
 */
@Service
public class PDoctorServiceImpl implements IPDoctorService
{
    @Autowired
    private PDoctorMapper doctorMapper;

    @Override
    public List<PDoctor> selectPDoctorList(PDoctor doctor)
    {
        return doctorMapper.selectPDoctorList(doctor);
    }

    @Override
    public PDoctor selectPDoctorById(Long id)
    {
        return doctorMapper.selectPDoctorById(id);
    }

    @Override
    public int insertPDoctor(PDoctor doctor)
    {
        return doctorMapper.insertPDoctor(doctor);
    }

    @Override
    public int updatePDoctor(PDoctor doctor)
    {
        return doctorMapper.updatePDoctor(doctor);
    }

    @Override
    public int deletePDoctorByIds(Long[] ids)
    {
        return doctorMapper.deletePDoctorByIds(ids);
    }

    @Override
    public int deletePDoctorById(Long id)
    {
        return doctorMapper.deletePDoctorById(id);
    }
}
