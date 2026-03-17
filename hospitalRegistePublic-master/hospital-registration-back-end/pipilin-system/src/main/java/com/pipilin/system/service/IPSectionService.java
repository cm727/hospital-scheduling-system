package com.pipilin.system.service;

import java.util.List;
import com.pipilin.system.domain.PSection;

/**
 * 科室服务接口
 * 
 * @author 931708230@qq.com
 */
public interface IPSectionService
{
    /**
     * 查询科室列表
     * 
     * @param section 科室信息
     * @return 科室集合
     */
    public List<PSection> selectPSectionList(PSection section);

    /**
     * 查询科室信息
     * 
     * @param id 科室ID
     * @return 科室信息
     */
    public PSection selectPSectionById(Long id);

    /**
     * 新增科室
     * 
     * @param section 科室信息
     * @return 结果
     */
    public int insertPSection(PSection section);

    /**
     * 修改科室
     * 
     * @param section 科室信息
     * @return 结果
     */
    public int updatePSection(PSection section);

    /**
     * 批量删除科室
     * 
     * @param ids 需要删除的科室ID
     * @return 结果
     */
    public int deletePSectionByIds(Long[] ids);

    /**
     * 删除科室信息
     * 
     * @param id 科室ID
     * @return 结果
     */
    public int deletePSectionById(Long id);
}
