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
import com.pipilin.system.domain.PSchedulingWish;
import com.pipilin.system.service.IPSchedulingWishService;

/**
 * 排班意愿控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/schedulingWish")
public class PSchedulingWishController extends BaseController
{
    @Autowired
    private IPSchedulingWishService schedulingWishService;

    /**
     * 获取排班意愿列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PSchedulingWish schedulingWish)
    {
        startPage();
        List<PSchedulingWish> list = schedulingWishService.selectPSchedulingWishList(schedulingWish);
        return getDataTable(list);
    }

    /**
     * 获取排班意愿详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(schedulingWishService.selectPSchedulingWishById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增排班意愿
     */
    @Anonymous
    @Log(title = "排班意愿管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PSchedulingWish schedulingWish)
    {
        return toAjax(schedulingWishService.insertPSchedulingWish(schedulingWish));
    }

    /**
     * 修改排班意愿
     */
    @Anonymous
    @Log(title = "排班意愿管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PSchedulingWish schedulingWish)
    {
        return toAjax(schedulingWishService.updatePSchedulingWish(schedulingWish));
    }

    /**
     * 删除排班意愿
     */
    @Anonymous
    @Log(title = "排班意愿管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(schedulingWishService.deletePSchedulingWishByIds(ids));
    }

    /**
     * 删除单个排班意愿
     */
    @Anonymous
    @Log(title = "排班意愿管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(schedulingWishService.deletePSchedulingWishById(id));
    }

    /**
     * 处理排班意愿
     */
    @Anonymous
    @Log(title = "排班意愿管理", businessType = BusinessType.UPDATE)
    @PutMapping("/handle/{id}")
    public AjaxResult handle(@PathVariable Long id, @RequestBody PSchedulingWish wish)
    {
        return toAjax(schedulingWishService.handlePSchedulingWish(id, wish.getStatus(), wish.getRemark()));
    }
}
