package com.pipilin.web.controller.system;

import com.pipilin.common.core.controller.BaseController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.common.core.page.TableDataInfo;
import com.pipilin.system.domain.PCollect;
import com.pipilin.system.service.IPCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏管理Controller
 *
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/collect")
public class PCollectController extends BaseController
{
    @Autowired
    private IPCollectService pCollectService;

    /**
     * 查询收藏列表
     */
    @GetMapping("/list")
    public TableDataInfo list(PCollect pCollect)
    {
        startPage();
        List<PCollect> list = pCollectService.selectPCollectList(pCollect);
        return getDataTable(list);
    }

    /**
     * 获取收藏详细信息
     */
    @GetMapping(value = "/{collectId}")
    public AjaxResult getInfo(@PathVariable("collectId") Long collectId)
    {
        return success(pCollectService.selectPCollectById(collectId));
    }

    /**
     * 新增收藏
     */
    @PostMapping
    public AjaxResult add(@RequestBody PCollect pCollect)
    {
        return toAjax(pCollectService.insertPCollect(pCollect));
    }

    /**
     * 修改收藏
     */
    @PutMapping
    public AjaxResult edit(@RequestBody PCollect pCollect)
    {
        return toAjax(pCollectService.updatePCollect(pCollect));
    }

    /**
     * 删除收藏
     */
    @DeleteMapping("/{collectIds}")
    public AjaxResult remove(@PathVariable Long[] collectIds)
    {
        return toAjax(pCollectService.deletePCollectByIds(collectIds));
    }
}
