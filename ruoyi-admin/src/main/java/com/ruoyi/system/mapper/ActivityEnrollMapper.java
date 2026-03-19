package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ActivityEnroll;

/**
 * 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果Mapper接口
 * 
 * @author zeven
 * @date 2025-11-20
 */
public interface ActivityEnrollMapper 
{
    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param enrollId 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
    public ActivityEnroll selectActivityEnrollByEnrollId(Long enrollId);

    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     *
     * @param enrollId 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
    public int selectActivityEnrollByUserId(ActivityEnroll activityEnroll);
    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果集合
     */
    public List<ActivityEnroll> selectActivityEnrollList(ActivityEnroll activityEnroll);

    /**
     * 查报名审核
     */
    public List<ActivityEnroll> selectActivityEnrollListByPublisherId(ActivityEnroll activityEnroll);

    /**
     * 新增学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 结果
     */
    public int insertActivityEnroll(ActivityEnroll activityEnroll);

    /**
     * 修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param activityEnroll 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * @return 结果
     */
    public int updateActivityEnroll(ActivityEnroll activityEnroll);

    /**
     * 删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param enrollId 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果主键
     * @return 结果
     */
    public int deleteActivityEnrollByEnrollId(Long enrollId);

    /**
     * 批量删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     * 
     * @param enrollIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteActivityEnrollByEnrollIds(String[] enrollIds);
}
