package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ActivityCheckinMapper;
import com.ruoyi.system.domain.ActivityCheckin;
import com.ruoyi.system.service.IActivityCheckinService;

/**
 * 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式Service业务层处理
 * 
 * @author zeven
 * @date 2025-11-20
 */
@Service
public class ActivityCheckinServiceImpl implements IActivityCheckinService 
{
    @Autowired
    private ActivityCheckinMapper activityCheckinMapper;

    /**
     * 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param checkinId 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键
     * @return 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
    @Override
    public ActivityCheckin selectActivityCheckinByCheckinId(String checkinId)
    {
        return activityCheckinMapper.selectActivityCheckinByCheckinId(checkinId);
    }

    @Override
    public List<ActivityCheckin> selectActivityCheckinNotRepeat(ActivityCheckin activityCheckin) {
        return activityCheckinMapper.selectActivityCheckinNotRepeat(activityCheckin);
    }

    /**
     * 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
    @Override
    public List<ActivityCheckin> selectActivityCheckinList(ActivityCheckin activityCheckin)
    {
        return activityCheckinMapper.selectActivityCheckinList(activityCheckin);
    }

    /**
     * 新增学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 结果
     */
    @Override
    public int insertActivityCheckin(ActivityCheckin activityCheckin)
    {
        activityCheckin.setCreateTime(DateUtils.getNowDate());
        return activityCheckinMapper.insertActivityCheckin(activityCheckin);
    }

    /**
     * 修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param activityCheckin 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * @return 结果
     */
    @Override
    public int updateActivityCheckin(ActivityCheckin activityCheckin)
    {
        return activityCheckinMapper.updateActivityCheckin(activityCheckin);
    }

    /**
     * 批量删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     * 
     * @param checkinIds 需要删除的学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键
     * @return 结果
     */
    @Override
    public int deleteActivityCheckinByCheckinIds(Long[] checkinIds)
    {
        return activityCheckinMapper.deleteActivityCheckinByCheckinIds(checkinIds);
    }

    /**
     * 删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式信息
     * 
     * @param checkinId 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式主键
     * @return 结果
     */
    @Override
    public int deleteActivityCheckinByCheckinId(Long checkinId)
    {
        return activityCheckinMapper.deleteActivityCheckinByCheckinId(checkinId);
    }
}
