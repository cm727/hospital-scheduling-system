package com.pipilin.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.annotation.Anonymous;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.common.core.page.TableDataInfo;
import com.pipilin.system.service.IPSectionService;
import com.pipilin.system.domain.PSection;

/**
 * 科室管理控制器
 * 
 * @author 931708230@qq.com
 */
@Anonymous
@RestController
@RequestMapping("/system/section")
public class PSectionController
{
    @Autowired
    private IPSectionService sectionService;

    /**
     * 获取科室列表
     */
    @GetMapping("/list")
    public TableDataInfo list(PSection section)
    {
        List<PSection> list = sectionService.selectPSectionList(section);
        return getDataTable(list);
    }
    
    /**
     * 响应返回结果
     */
    protected TableDataInfo getDataTable(List<?> list)
    {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(200);
        rspData.setRows(list);
        rspData.setTotal(list.size());
        return rspData;
    }

    /**
     * 获取科室详情
     */
    @GetMapping("/info/{id}")
    public AjaxResult info(Long id)
    {
        PSection section = sectionService.selectPSectionById(id);
        return AjaxResult.success(section);
    }

    /**
     * 添加科室
     */
    @PostMapping
    public AjaxResult add(@RequestBody PSection section)
    {
        return toAjax(sectionService.insertPSection(section));
    }

    /**
     * 编辑科室
     */
    @PutMapping
    public AjaxResult edit(@RequestBody PSection section)
    {
        return toAjax(sectionService.updatePSection(section));
    }

    /**
     * 删除科室
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestBody DeleteRequest request) {
        try {
            System.out.println("删除科室请求参数: " + java.util.Arrays.toString(request.getIds()));
            // 将String[]转换为Long[]
            String[] stringIds = request.getIds();
            Long[] longIds = new Long[stringIds.length];
            for (int i = 0; i < stringIds.length; i++) {
                longIds[i] = Long.parseLong(stringIds[i]);
            }
            int rows = sectionService.deletePSectionByIds(longIds);
            System.out.println("删除科室影响行数: " + rows);
            return toAjax(rows);
        } catch (Exception e) {
            System.err.println("删除科室失败: " + e.getMessage());
            e.printStackTrace();
            return AjaxResult.error("删除失败: " + e.getMessage());
        }
    }
    
    /**
     * 删除请求参数
     */
    static class DeleteRequest {
        private String[] ids;
        
        public String[] getIds() {
            return ids;
        }
        
        public void setIds(String[] ids) {
            this.ids = ids;
        }
    }

    /**
     * 响应返回结果
     */
    protected AjaxResult toAjax(int rows)
    {
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }
}
