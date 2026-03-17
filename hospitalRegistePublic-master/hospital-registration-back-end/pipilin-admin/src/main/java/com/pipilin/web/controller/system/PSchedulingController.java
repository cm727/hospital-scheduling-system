package com.pipilin.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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
import com.pipilin.system.domain.PScheduling;
import com.pipilin.system.service.IPSchedulingService;

/**
 * 医生排班控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/scheduling")
public class PSchedulingController extends BaseController
{
    @Autowired
    private IPSchedulingService schedulingService;

    /**
     * 获取排班列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PScheduling scheduling)
    {
        startPage();
        List<PScheduling> list = schedulingService.selectPSchedulingList(scheduling);
        return getDataTable(list);
    }

    /**
     * 获取排班详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(schedulingService.selectPSchedulingById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增排班
     */
    @Anonymous
    @Log(title = "排班管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PScheduling scheduling)
    {
        scheduling.setCurrentNumber(0);
        scheduling.setStatus("0");
        return toAjax(schedulingService.insertPScheduling(scheduling));
    }

    /**
     * 修改排班
     */
    @Anonymous
    @Log(title = "排班管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PScheduling scheduling)
    {
        return toAjax(schedulingService.updatePScheduling(scheduling));
    }

    /**
     * 删除排班
     */
    @Anonymous
    @Log(title = "排班管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(schedulingService.deletePSchedulingByIds(ids));
    }

    /**
     * 删除单个排班
     */
    @Anonymous
    @Log(title = "排班管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(schedulingService.deletePSchedulingById(id));
    }
}
