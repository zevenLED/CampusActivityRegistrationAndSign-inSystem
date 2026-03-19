package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ActivityEnrollMapper;
import com.ruoyi.system.domain.ActivityEnroll;
import com.ruoyi.system.service.IActivityEnrollService;

/**
 * 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果Service业务层处理
 * 
 * @author zeven
 * @date 2025-11-20
 */
@Service
public class ActivityEnrollServiceImpl implements IActivityEnrollService 
{
    @Autowired
    private ActivityEnrollMapper activityEnrollMapper;

    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param enrollId 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
    @Override
    public ActivityEnroll selectActivityEnrollByEnrollId(Long enrollId)
    {
        return activityEnrollMapper.selectActivityEnrollByEnrollId(enrollId);
    }

    @Override
    public int selectActivityEnrollByUserId(ActivityEnroll activityEnroll) {
        int num = activityEnrollMapper.selectActivityEnrollByUserId(activityEnroll);
        return num;
    }

    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
    @Override
    public List<ActivityEnroll> selectActivityEnrollList(ActivityEnroll activityEnroll)
    {
        return activityEnrollMapper.selectActivityEnrollList(activityEnroll);
    }

    @Override
    public List<ActivityEnroll> selectActivityEnrollListByPublisherId(ActivityEnroll activityEnroll) {
        return activityEnrollMapper.selectActivityEnrollListByPublisherId(activityEnroll);
    }

    /**
     * 新增学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 结果
     */
    @Override
    public int insertActivityEnroll(ActivityEnroll activityEnroll)
    {
        return activityEnrollMapper.insertActivityEnroll(activityEnroll);
    }

    /**
     * 修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 结果
     */
    @Override
    public int updateActivityEnroll(ActivityEnroll activityEnroll)
    {
        return activityEnrollMapper.updateActivityEnroll(activityEnroll);
    }

    /**
     * 批量删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param enrollIds 需要删除的学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 结果
     */
    @Override
    public int deleteActivityEnrollByEnrollIds(String[] enrollIds)
    {
        return activityEnrollMapper.deleteActivityEnrollByEnrollIds(enrollIds);
    }

    /**
     * 删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果信息
     * 
     * @param enrollId 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 结果
     */
    @Override
    public int deleteActivityEnrollByEnrollId(Long enrollId)
    {
        return activityEnrollMapper.deleteActivityEnrollByEnrollId(enrollId);
    }
}
