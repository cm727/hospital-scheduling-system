package com.pipilin.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.common.core.domain.model.LoginUser;
import com.pipilin.common.utils.SecurityUtils;
import com.pipilin.system.service.IPEvaluateService;
import com.pipilin.system.domain.PEvaluate;

/**
 * 评价管理控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/evaluate")
public class PEvaluateController
{
    @Autowired
    private IPEvaluateService evaluateService;

    /**
     * 获取评价列表
     */
    @GetMapping("/list")
    public AjaxResult list(PEvaluate evaluate)
    {
        List<PEvaluate> list = evaluateService.selectPEvaluateList(evaluate);
        return AjaxResult.success(list);
    }

    /**
     * 获取评价详情
     */
    @GetMapping("/info/{id}")
    public AjaxResult info(Long id)
    {
        PEvaluate evaluate = evaluateService.selectPEvaluateById(id);
        return AjaxResult.success(evaluate);
    }

    /**
     * 删除评价
     */
    @PostMapping("/remove")
    public AjaxResult remove(Long[] ids)
    {
        return toAjax(evaluateService.deletePEvaluateByIds(ids));
    }

    /**
     * 状态修改
     */
    @PostMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody PEvaluate evaluate)
    {
        return toAjax(evaluateService.updatePEvaluateStatus(evaluate));
    }

    /**
     * 响应返回结果
     */
    protected AjaxResult toAjax(int rows)
    {
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }
}
