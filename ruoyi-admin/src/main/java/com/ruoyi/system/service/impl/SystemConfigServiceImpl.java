package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SystemConfigMapper;
import com.ruoyi.system.domain.SystemConfig;
import com.ruoyi.system.service.ISystemConfigService;

/**
 * 系统配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
@Service
public class SystemConfigServiceImpl implements ISystemConfigService 
{
    @Autowired
    private SystemConfigMapper systemConfigMapper;

    /**
     * 查询系统配置
     * 
     * @param id 系统配置主键
     * @return 系统配置
     */
    @Override
    public SystemConfig selectSystemConfigById(String id)
    {
        return systemConfigMapper.selectSystemConfigById(id);
    }

    /**
     * 查询系统配置列表
     * 
     * @param systemConfig 系统配置
     * @return 系统配置
     */
    @Override
    public List<SystemConfig> selectSystemConfigList(SystemConfig systemConfig)
    {
        return systemConfigMapper.selectSystemConfigList(systemConfig);
    }

    /**
     * 新增系统配置
     * 
     * @param systemConfig 系统配置
     * @return 结果
     */
    @Override
    public int insertSystemConfig(SystemConfig systemConfig)
    {
        return systemConfigMapper.insertSystemConfig(systemConfig);
    }

    /**
     * 修改系统配置
     * 
     * @param systemConfig 系统配置
     * @return 结果
     */
    @Override
    public int updateSystemConfig(SystemConfig systemConfig)
    {
        return systemConfigMapper.updateSystemConfig(systemConfig);
    }

    /**
     * 批量删除系统配置
     * 
     * @param ids 需要删除的系统配置主键
     * @return 结果
     */
    @Override
    public int deleteSystemConfigByIds(String[] ids)
    {
        return systemConfigMapper.deleteSystemConfigByIds(ids);
    }

    /**
     * 删除系统配置信息
     * 
     * @param id 系统配置主键
     * @return 结果
     */
    @Override
    public int deleteSystemConfigById(String id)
    {
        return systemConfigMapper.deleteSystemConfigById(id);
    }
}
