package com.pipilin.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.annotation.Anonymous;
import com.pipilin.common.annotation.Log;
import com.pipilin.common.core.controller.BaseController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.common.core.page.TableDataInfo;
import com.pipilin.common.enums.BusinessType;
import com.pipilin.system.domain.PSchedulingChange;
import com.pipilin.system.service.IPSchedulingChangeService;

/**
 * 调班申请控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/schedulingChange")
public class PSchedulingChangeController extends BaseController
{
    @Autowired
    private IPSchedulingChangeService schedulingChangeService;

    /**
     * 获取调班申请列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PSchedulingChange schedulingChange)
    {
        startPage();
        List<PSchedulingChange> list = schedulingChangeService.selectPSchedulingChangeList(schedulingChange);
        return getDataTable(list);
    }

    /**
     * 获取调班申请详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(schedulingChangeService.selectPSchedulingChangeById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增调班申请
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PSchedulingChange schedulingChange)
    {
        return toAjax(schedulingChangeService.insertPSchedulingChange(schedulingChange));
    }

    /**
     * 修改调班申请
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PSchedulingChange schedulingChange)
    {
        return toAjax(schedulingChangeService.updatePSchedulingChange(schedulingChange));
    }

    /**
     * 删除调班申请
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(schedulingChangeService.deletePSchedulingChangeByIds(ids));
    }

    /**
     * 删除单个调班申请
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(schedulingChangeService.deletePSchedulingChangeById(id));
    }

    /**
     * 审批调班申请
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.UPDATE)
    @PutMapping("/approve/{id}")
    public AjaxResult approve(@PathVariable Long id, @RequestBody PSchedulingChange change)
    {
        return toAjax(schedulingChangeService.approvePSchedulingChange(id, change.getStatus(), change.getApprovalRemark()));
    }

    /**
     * 执行调班操作
     */
    @Anonymous
    @Log(title = "调班申请管理", businessType = BusinessType.UPDATE)
    @PutMapping("/execute/{id}")
    public AjaxResult execute(@PathVariable Long id)
    {
        return toAjax(schedulingChangeService.executeSchedulingChange(id));
    }
}
