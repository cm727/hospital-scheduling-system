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
import com.pipilin.system.domain.PAttendance;
import com.pipilin.system.service.IPAttendanceService;

/**
 * 考勤记录控制器
 * 
 * @author 931708230@qq.com
 */
@RestController
@RequestMapping("/system/attendance")
public class PAttendanceController extends BaseController
{
    @Autowired
    private IPAttendanceService attendanceService;

    /**
     * 获取考勤记录列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(PAttendance attendance)
    {
        startPage();
        List<PAttendance> list = attendanceService.selectPAttendanceList(attendance);
        return getDataTable(list);
    }

    /**
     * 获取考勤记录详细信息
     */
    @Anonymous
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        if (id != null)
        {
            return AjaxResult.success(attendanceService.selectPAttendanceById(id));
        }
        return AjaxResult.success();
    }

    /**
     * 新增考勤记录
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PAttendance attendance)
    {
        return toAjax(attendanceService.insertPAttendance(attendance));
    }

    /**
     * 修改考勤记录
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PAttendance attendance)
    {
        return toAjax(attendanceService.updatePAttendance(attendance));
    }

    /**
     * 删除考勤记录
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attendanceService.deletePAttendanceByIds(ids));
    }

    /**
     * 删除单个考勤记录
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id)
    {
        return toAjax(attendanceService.deletePAttendanceById(id));
    }

    /**
     * 自动生成考勤记录
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.INSERT)
    @PostMapping("/auto-generate")
    public AjaxResult autoGenerate(@RequestBody String date)
    {
        return toAjax(attendanceService.autoGenerateAttendance(date));
    }

    /**
     * 批量更新考勤状态
     */
    @Anonymous
    @Log(title = "考勤管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch-update")
    public AjaxResult batchUpdate(@RequestBody List<PAttendance> attendanceList)
    {
        return toAjax(attendanceService.batchUpdateAttendanceStatus(attendanceList));
    }
}