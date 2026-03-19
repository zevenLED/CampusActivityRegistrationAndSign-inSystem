package com.ruoyi.system.controller;

import java.util.List;
import java.util.UUID;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SystemConfig;
import com.ruoyi.system.service.ISystemConfigService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 系统配置Controller
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
@RestController
@RequestMapping("/system/systemConfig")
public class SystemConfigController extends BaseController
{
    @Autowired
    private ISystemConfigService systemConfigService;

    /**
     * 查询系统配置列表
     */
//    @PreAuthorize("@ss.hasPermi('system:systemConfig:list')")
    @GetMapping("/list")
    public TableDataInfo list(SystemConfig systemConfig)
    {
        startPage();
        List<SystemConfig> list = systemConfigService.selectSystemConfigList(systemConfig);
        return getDataTable(list);
    }

    /**
     * 导出系统配置列表
     */
    @PreAuthorize("@ss.hasPermi('system:systemConfig:export')")
    @Log(title = "系统配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SystemConfig systemConfig)
    {
        List<SystemConfig> list = systemConfigService.selectSystemConfigList(systemConfig);
        ExcelUtil<SystemConfig> util = new ExcelUtil<SystemConfig>(SystemConfig.class);
        util.exportExcel(response, list, "系统配置数据");
    }

    /**
     * 获取系统配置详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:systemConfig:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(systemConfigService.selectSystemConfigById(id));
    }

    /**
     * 新增系统配置
     */
    @PreAuthorize("@ss.hasPermi('system:systemConfig:add')")
    @Log(title = "系统配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SystemConfig systemConfig)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        systemConfig.setId(uuid);
        return toAjax(systemConfigService.insertSystemConfig(systemConfig));
    }

    /**
     * 修改系统配置
     */
    @PreAuthorize("@ss.hasPermi('system:systemConfig:edit')")
    @Log(title = "系统配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SystemConfig systemConfig)
    {
        return toAjax(systemConfigService.updateSystemConfig(systemConfig));
    }

    /**
     * 删除系统配置
     */
    @PreAuthorize("@ss.hasPermi('system:systemConfig:remove')")
    @Log(title = "系统配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(systemConfigService.deleteSystemConfigByIds(ids));
    }
}
