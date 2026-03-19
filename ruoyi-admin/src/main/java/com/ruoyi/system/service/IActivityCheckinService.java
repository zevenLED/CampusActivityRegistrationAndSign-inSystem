package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ActivityCheckin;

/**
 * 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式Service接口
 * 
 * @author zeven
 * @date 2025-11-20
 */
public interface IActivityCheckinService 
{
    /**
     * 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param checkinId 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键
     * @return 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
    public ActivityCheckin selectActivityCheckinByCheckinId(String checkinId);

    /**
     * 查重复签到
     *
     */
    public List<ActivityCheckin> selectActivityCheckinNotRepeat(ActivityCheckin activityCheckin);

    /**
     * 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式集合
     */
    public List<ActivityCheckin> selectActivityCheckinList(ActivityCheckin activityCheckin);

    /**
     * 新增学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 结果
     */
    public int insertActivityCheckin(ActivityCheckin activityCheckin);

    /**
     * 修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 结果
     */
    public int updateActivityCheckin(ActivityCheckin activityCheckin);

    /**
     * 批量删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param checkinIds 需要删除的学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键集合
     * @return 结果
     */
    public int deleteActivityCheckinByCheckinIds(Long[] checkinIds);

    /**
     * 删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式信息
     * 
     * @param checkinId 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键
     * @return 结果
     */
    public int deleteActivityCheckinByCheckinId(Long checkinId);
}
