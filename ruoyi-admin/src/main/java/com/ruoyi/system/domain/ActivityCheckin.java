package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式对象 activity_checkin
 * 
 * @author zeven
 * @date 2025-11-20
 */
public class ActivityCheckin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 签到记录唯一ID（自增主键） */
    private String checkinId;

    /** 关联活动主表activity.id，标识签到的活动 */
    @Excel(name = "关联活动主表activity.id，标识签到的活动")
    private String activityId;

    /** 关联报名表activity_enroll.enroll_id（已报名用户签到，非必填适配临时报名） */
    @Excel(name = "关联报名表activity_enroll.enroll_id", readConverterExp = "已=报名用户签到，非必填适配临时报名")
    private String enrollId;

    /** 关联用户表user.id，标识签到用户（与报名表用户一致或临时用户） */
    @Excel(name = "关联用户表user.id，标识签到用户", readConverterExp = "与=报名表用户一致或临时用户")
    private String userId;

    /** 签到用户姓名（冗余存储，提升查询效率） */
    @Excel(name = "签到用户姓名", readConverterExp = "冗=余存储，提升查询效率")
    private String userName;

    /** 用户类型：1-学生 2-教职工 3-校外人员（同报名表） */
    @Excel(name = "用户类型：1-学生 2-教职工 3-校外人员", readConverterExp = "同=报名表")
    private Long userType;

    /** 签到方式：1-扫码签到 2-刷卡签到 3-人工录入 4-人脸签到 */
    @Excel(name = "签到方式：1-扫码签到 2-刷卡签到 3-人工录入 4-人脸签到")
    private Long checkinType;

    /** 签到时间（精确到秒，自动记录） */
    @Excel(name = "签到时间", readConverterExp = "精=确到秒，自动记录")
    private Date checkinTime;

    /** 签退时间（可选，用于统计参与时长的活动如培训、志愿活动） */
    @Excel(name = "签退时间", readConverterExp = "可=选，用于统计参与时长的活动如培训、志愿活动")
    private Date checkoutTime;

    /** 签到状态：1-正常签到 2-迟到 3-早退 4-缺席 5-补签 */
    @Excel(name = "签到状态：1-正常签到 2-迟到 3-早退 4-缺席 5-补签")
    private Long checkinStatus;

    /** 迟到分钟数（仅checkin_status=2时有效，自动计算） */
    @Excel(name = "迟到分钟数", readConverterExp = "仅=checkin_status=2时有效，自动计算")
    private Long lateMinute;

    /** 早退分钟数（仅checkin_status=3时有效，自动计算） */
    @Excel(name = "早退分钟数", readConverterExp = "仅=checkin_status=3时有效，自动计算")
    private Long earlyMinute;

    /** 签到操作员ID（关联user.id，人工签到/补签时记录） */
    @Excel(name = "签到操作员ID", readConverterExp = "关=联user.id，人工签到/补签时记录")
    private Long checkinOperatorId;

    /** 签到备注（如"补签原因：临时有课""迟到原因：交通堵塞"） */
    @Excel(name = "签到备注", readConverterExp = "如=" +
            "" +
            "" +
            "")
    private String checkinRemark;

    /** 逻辑删除：0-正常 1-删除（避免物理删除数据） */
    @Excel(name = "逻辑删除：0-正常 1-删除", readConverterExp = "避=免物理删除数据")
    private Long isDeleted;

    public void setCheckinId(String checkinId)
    {
        this.checkinId = checkinId;
    }

    public String getCheckinId()
    {
        return checkinId;
    }

    public void setActivityId(String activityId)
    {
        this.activityId = activityId;
    }

    public String getActivityId()
    {
        return activityId;
    }

    public void setEnrollId(String enrollId)
    {
        this.enrollId = enrollId;
    }

    public String getEnrollId()
    {
        return enrollId;
    }

    public void setUserId(String userId)
    {
        this.userId = userId;
    }

    public String getUserId()
    {
        return userId;
    }

    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    public String getUserName() 
    {
        return userName;
    }

    public void setUserType(Long userType) 
    {
        this.userType = userType;
    }

    public Long getUserType() 
    {
        return userType;
    }

    public void setCheckinType(Long checkinType) 
    {
        this.checkinType = checkinType;
    }

    public Long getCheckinType() 
    {
        return checkinType;
    }

    public void setCheckinTime(Date checkinTime) 
    {
        this.checkinTime = checkinTime;
    }

    public Date getCheckinTime() 
    {
        return checkinTime;
    }

    public void setCheckoutTime(Date checkoutTime) 
    {
        this.checkoutTime = checkoutTime;
    }

    public Date getCheckoutTime() 
    {
        return checkoutTime;
    }

    public void setCheckinStatus(Long checkinStatus) 
    {
        this.checkinStatus = checkinStatus;
    }

    public Long getCheckinStatus() 
    {
        return checkinStatus;
    }

    public void setLateMinute(Long lateMinute) 
    {
        this.lateMinute = lateMinute;
    }

    public Long getLateMinute() 
    {
        return lateMinute;
    }

    public void setEarlyMinute(Long earlyMinute) 
    {
        this.earlyMinute = earlyMinute;
    }

    public Long getEarlyMinute() 
    {
        return earlyMinute;
    }

    public void setCheckinOperatorId(Long checkinOperatorId) 
    {
        this.checkinOperatorId = checkinOperatorId;
    }

    public Long getCheckinOperatorId() 
    {
        return checkinOperatorId;
    }

    public void setCheckinRemark(String checkinRemark) 
    {
        this.checkinRemark = checkinRemark;
    }

    public String getCheckinRemark() 
    {
        return checkinRemark;
    }

    public void setIsDeleted(Long isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("checkinId", getCheckinId())
            .append("activityId", getActivityId())
            .append("enrollId", getEnrollId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userType", getUserType())
            .append("checkinType", getCheckinType())
            .append("checkinTime", getCheckinTime())
            .append("checkoutTime", getCheckoutTime())
            .append("checkinStatus", getCheckinStatus())
            .append("lateMinute", getLateMinute())
            .append("earlyMinute", getEarlyMinute())
            .append("checkinOperatorId", getCheckinOperatorId())
            .append("checkinRemark", getCheckinRemark())
            .append("createTime", getCreateTime())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
