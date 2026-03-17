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
import com.pipilin.system.domain.PSchedulingType;
import com.pipilin.system.service.IPSchedulingTypeService;

/**
 * 排班类型控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/schedulingType")
public class PSchedulingTypeController extends BaseController
{
    @Autowired
    private IPSchedulingTypeService schedulingTypeService;

    /**
     * 获取排班类型列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PSchedulingType schedulingType)
    {
        startPage();
        List<PSchedulingType> list = schedulingTypeService.selectPSchedulingTypeList(schedulingType);
        return getDataTable(list);
    }

    /**
     * 获取排班类型详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(schedulingTypeService.selectPSchedulingTypeById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增排班类型
     */
    @Anonymous
    @Log(title = "排班类型管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PSchedulingType schedulingType)
    {
        schedulingType.setStatus("0");
        return toAjax(schedulingTypeService.insertPSchedulingType(schedulingType));
    }

    /**
     * 修改排班类型
     */
    @Anonymous
    @Log(title = "排班类型管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PSchedulingType schedulingType)
    {
        return toAjax(schedulingTypeService.updatePSchedulingType(schedulingType));
    }

    /**
     * 删除排班类型
     */
    @Anonymous
    @Log(title = "排班类型管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(schedulingTypeService.deletePSchedulingTypeByIds(ids));
    }

    /**
     * 删除单个排班类型
     */
    @Anonymous
    @Log(title = "排班类型管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(schedulingTypeService.deletePSchedulingTypeById(id));
    }
}