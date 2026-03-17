package com.pipilin.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pipilin.common.annotation.Anonymous;
import com.pipilin.common.core.controller.BaseController;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.common.core.page.TableDataInfo;
import com.pipilin.system.service.IPDoctorService;
import com.pipilin.system.domain.PDoctor;

/**
 * 医生管理控制器
 * 
 * @author 931708230@qq.com
 */
@Anonymous
@RestController
@RequestMapping("/system/doctor")
public class PDoctorController extends BaseController
{
    @Autowired
    private IPDoctorService doctorService;

    /**
     * 获取医生列表
     */
    @GetMapping("/list")
    public TableDataInfo list(PDoctor doctor)
    {
        startPage();
        List<PDoctor> list = doctorService.selectPDoctorList(doctor);
        return getDataTable(list);
    }

    /**
     * 获取医生详情
     */
    @GetMapping("/info/{id}")
    public AjaxResult info(Long id)
    {
        PDoctor doctor = doctorService.selectPDoctorById(id);
        return AjaxResult.success(doctor);
    }

    /**
     * 新增医生信息
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody PDoctor doctor)
    {
        return toAjax(doctorService.insertPDoctor(doctor));
    }

    /**
     * 编辑医生信息
     */
    @Anonymous
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody PDoctor doctor)
    {
        return toAjax(doctorService.updatePDoctor(doctor));
    }

    /**
     * 删除医生
     */
    @Anonymous
    @PostMapping("/remove")
    public AjaxResult remove(@RequestBody java.util.Map<String, Object> request) {
        try {
            System.out.println("=== 开始处理删除医生请求 ===");
            System.out.println("删除医生请求参数: " + request);
            
            // 检查请求体是否为空
            if (request == null) {
                System.err.println("删除医生失败: 请求体为空");
                return AjaxResult.error("删除失败: 请求体为空");
            }
            
            // 检查ids字段是否存在
            if (!request.containsKey("ids")) {
                System.err.println("删除医生失败: 请求体中没有ids字段");
                return AjaxResult.error("删除失败: 请求体中没有ids字段");
            }
            
            // 获取ids参数
            java.util.List<String> ids = (java.util.List<String>) request.get("ids");
            System.out.println("获取到的ids类型: " + (ids != null ? ids.getClass() : "null"));
            
            if (ids == null || ids.isEmpty()) {
                System.err.println("删除医生失败: 请求参数为空");
                return AjaxResult.error("删除失败: 请求参数为空");
            }
            
            System.out.println("删除医生请求ids: " + ids);
            
            // 检查ids中的元素
            for (int i = 0; i < ids.size(); i++) {
                System.out.println("ids[" + i + "]: " + ids.get(i));
            }
            
            // 将List<String>转换为Long[]
            try {
                Long[] longIds = ids.stream().map(Long::parseLong).toArray(Long[]::new);
                System.out.println("转换后的longIds: " + java.util.Arrays.toString(longIds));
                
                // 调用服务层删除方法
                System.out.println("调用doctorService.deletePDoctorByIds");
                int rows = doctorService.deletePDoctorByIds(longIds);
                System.out.println("删除医生影响行数: " + rows);
                
                // 返回结果
                if (rows > 0) {
                    System.out.println("删除医生成功");
                    System.out.println("=== 删除医生请求处理完成 ===");
                    return AjaxResult.success("删除成功");
                } else {
                    System.out.println("删除医生失败: 医生不存在");
                    System.out.println("=== 删除医生请求处理完成 ===");
                    return AjaxResult.error("删除失败: 医生不存在");
                }
            } catch (NumberFormatException e) {
                System.err.println("删除医生失败: ID格式错误 - " + e.getMessage());
                return AjaxResult.error("删除失败: ID格式错误");
            }
        } catch (Exception e) {
            System.err.println("删除医生失败: " + e.getMessage());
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
}
