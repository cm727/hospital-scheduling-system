package com.pipilin.web.controller.system;

import com.pipilin.common.annotation.Anonymous;
import com.pipilin.common.core.domain.AjaxResult;
import com.pipilin.system.mapper.PAttendanceMapper;
import com.pipilin.system.mapper.PDoctorMapper;
import com.pipilin.system.mapper.PSchedulingMapper;
import com.pipilin.system.mapper.SysUserMapper;
import com.pipilin.system.service.IPDoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * 系统概况控制器
 */
@RestController
@RequestMapping("/system/overview")
@Anonymous
public class SystemOverviewController {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private IPDoctorService doctorService;

    @Autowired
    private PSchedulingMapper pSchedulingMapper;

    @Autowired
    private PAttendanceMapper pAttendanceMapper;

    /**
     * 获取系统概况数据
     */
    @GetMapping("/data")
    public AjaxResult getOverviewData() {
        Map<String, Object> data = new HashMap<>();

        // 获取用户总数（与用户管理使用相同的方法）
        int userCount = sysUserMapper.selectCount();
        data.put("userCount", userCount);

        // 获取医生总数（与医生管理使用相同的方法）
        int doctorCount = doctorService.selectPDoctorList(null).size();
        data.put("doctorCount", doctorCount);

        // 获取今日排班数
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        // 这里需要根据实际的排班表结构来查询今日排班
        // 暂时返回一个模拟值
        data.put("scheduleCount", 48);

        // 获取出勤率
        // 这里需要根据实际的考勤表结构来计算出勤率
        // 暂时返回一个模拟值
        data.put("attendanceRate", 95.2);

        return AjaxResult.success(data);
    }

    /**
     * 测试添加用户
     */
    @GetMapping("/testAddUser")
    public AjaxResult testAddUser() {
        // 创建测试用户
        com.pipilin.common.core.domain.entity.SysUser user = new com.pipilin.common.core.domain.entity.SysUser();
        user.setUserName("testuser" + System.currentTimeMillis());
        user.setNickName("测试用户");
        user.setEmail("test" + System.currentTimeMillis() + "@example.com");
        user.setPhonenumber("138" + (System.currentTimeMillis() % 10000000)); // 确保电话号码不超过11位
        user.setPassword(com.pipilin.common.utils.SecurityUtils.encryptPassword("123456"));
        user.setStatus("1");
        user.setDelFlag("0");
        user.setCreateBy("system");
        user.setCreateTime(new java.util.Date());
        
        // 保存用户
        int result = sysUserMapper.insertUser(user);
        
        // 获取更新后的用户总数
        int userCount = sysUserMapper.selectCount();
        
        Map<String, Object> data = new HashMap<>();
        data.put("addResult", result);
        data.put("userCount", userCount);
        
        return AjaxResult.success(data);
    }
}
