package com.pipilin.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.system.service.IPPayService;
import com.pipilin.system.domain.PPay;

/**
 * 充值管理控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/pay")
public class PPayController
{
    @Autowired
    private IPPayService payService;

    /**
     * 获取充值记录列表
     */
    @GetMapping("/list")
    public AjaxResult list(PPay pay)
    {
        List<PPay> list = payService.selectPPayList(pay);
        return AjaxResult.success(list);
    }

    /**
     * 获取充值记录详情
     */
    @GetMapping("/info/{id}")
    public AjaxResult info(Long id)
    {
        PPay pay = payService.selectPPayById(id);
        return AjaxResult.success(pay);
    }

    /**
     * 删除充值记录
     */
    @PostMapping("/remove")
    public AjaxResult remove(Long[] ids)
    {
        return toAjax(payService.deletePPayByIds(ids));
    }

    /**
     * 状态修改
     */
    @PostMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody PPay pay)
    {
        return toAjax(payService.updatePPayStatus(pay));
    }

    /**
     * 响应返回结果
     */
    protected AjaxResult toAjax(int rows)
    {
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }
}
