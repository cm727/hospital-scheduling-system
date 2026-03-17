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
import com.pipilin.system.domain.PWorkload;
import com.pipilin.system.service.IPWorkloadService;

/**
 * 工作量统计控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/workload")
public class PWorkloadController extends BaseController
{
    @Autowired
    private IPWorkloadService workloadService;

    /**
     * 获取工作量统计列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PWorkload workload)
    {
        startPage();
        List<PWorkload> list = workloadService.selectPWorkloadList(workload);
        return getDataTable(list);
    }

    /**
     * 获取工作量统计详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(workloadService.selectPWorkloadById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增工作量统计
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PWorkload workload)
    {
        return toAjax(workloadService.insertPWorkload(workload));
    }

    /**
     * 修改工作量统计
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PWorkload workload)
    {
        return toAjax(workloadService.updatePWorkload(workload));
    }

    /**
     * 删除工作量统计
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(workloadService.deletePWorkloadByIds(ids));
    }

    /**
     * 删除单个工作量统计
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(workloadService.deletePWorkloadById(id));
    }

    /**
     * 计算医生工作量和夜班费
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.UPDATE)
    @PostMapping("/calculate/{doctorId}/{month}")
    public AjaxResult calculate(@PathVariable Long doctorId, @PathVariable String month)
    {
        return toAjax(workloadService.calculateWorkloadAndFee(doctorId, month));
    }

    /**
     * 批量计算科室工作量和夜班费
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.UPDATE)
    @PostMapping("/calculate-section/{sectionId}/{month}")
    public AjaxResult calculateSection(@PathVariable Long sectionId, @PathVariable String month)
    {
        return toAjax(workloadService.batchCalculateSectionWorkload(sectionId, month));
    }

    /**
     * 计算全院工作量和夜班费
     */
    @Anonymous
    @Log(title = "工作量管理", businessType = BusinessType.UPDATE)
    @PostMapping("/calculate-hospital/{month}")
    public AjaxResult calculateHospital(@PathVariable String month)
    {
        return toAjax(workloadService.calculateHospitalWorkload(month));
    }
}