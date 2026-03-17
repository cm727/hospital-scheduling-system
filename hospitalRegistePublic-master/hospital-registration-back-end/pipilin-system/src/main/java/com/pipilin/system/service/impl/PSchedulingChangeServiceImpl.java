package com.pipilin.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pipilin.system.mapper.PSchedulingChangeMapper;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.domain.PSchedulingChange;
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IPSchedulingChangeService;

/**
 * 调班申请Service实现
 * 
 * @author 931708230@qq.com
 */
@Service
public class PSchedulingChangeServiceImpl implements IPSchedulingChangeService
{
    @Autowired
    private PSchedulingChangeMapper schedulingChangeMapper;

    @Autowired
    private PSchedulingMapper schedulingMapper;

    @Override
    public List<PSchedulingChange> selectPSchedulingChangeList(PSchedulingChange schedulingChange)
    {
        return schedulingChangeMapper.selectPSchedulingChangeList(schedulingChange);
    }

    @Override
    public PSchedulingChange selectPSchedulingChangeById(Long id)
    {
        return schedulingChangeMapper.selectPSchedulingChangeById(id);
    }

    @Override
    public int insertPSchedulingChange(PSchedulingChange schedulingChange)
    {
        schedulingChange.setStatus("0"); // 默认状态为待审批
        return schedulingChangeMapper.insertPSchedulingChange(schedulingChange);
    }

    @Override
    public int updatePSchedulingChange(PSchedulingChange schedulingChange)
    {
        return schedulingChangeMapper.updatePSchedulingChange(schedulingChange);
    }

    @Override
    public int deletePSchedulingChangeById(Long id)
    {
        return schedulingChangeMapper.deletePSchedulingChangeById(id);
    }

    @Override
    public int deletePSchedulingChangeByIds(Long[] ids)
    {
        return schedulingChangeMapper.deletePSchedulingChangeByIds(ids);
    }

    @Override
    public int approvePSchedulingChange(Long id, String status, String approvalRemark)
    {
        PSchedulingChange change = schedulingChangeMapper.selectPSchedulingChangeById(id);
        if (change != null) {
            change.setStatus(status);
            change.setApprovalRemark(approvalRemark);
            int result = schedulingChangeMapper.updatePSchedulingChange(change);
            
            // 如果审批通过，执行调班操作
            if ("1".equals(status)) {
                executeSchedulingChange(id);
            }
            
            return result;
        }
        return 0;
    }

    @Override
    public int executeSchedulingChange(Long changeId)
    {
        PSchedulingChange change = schedulingChangeMapper.selectPSchedulingChangeById(changeId);
        if (change != null && "1".equals(change.getStatus())) {
            try {
                // 获取原排班和目标排班
                PScheduling originalScheduling = schedulingMapper.selectPSchedulingById(change.getOriginalSchedulingId());
                PScheduling targetScheduling = schedulingMapper.selectPSchedulingById(change.getTargetSchedulingId());
                
                if (originalScheduling != null && targetScheduling != null) {
                    // 交换排班的医生信息
                    String originalDoctorName = originalScheduling.getDoctorName();
                    Long originalDoctorId = originalScheduling.getDoctorId();
                    
                    // 更新原排班
                    originalScheduling.setDoctorId(change.getTargetId());
                    originalScheduling.setDoctorName(change.getTargetName());
                    schedulingMapper.updatePScheduling(originalScheduling);
                    
                    // 更新目标排班
                    targetScheduling.setDoctorId(change.getApplicantId());
                    targetScheduling.setDoctorName(change.getApplicantName());
                    schedulingMapper.updatePScheduling(targetScheduling);
                    
                    return 1;
                }
            } catch (Exception e) {
                // 记录错误，但不影响流程
                e.printStackTrace();
            }
        }
        return 0;
    }
}
