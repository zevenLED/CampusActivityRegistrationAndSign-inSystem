package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果对象 activity_enroll
 * 
 * @author zeven
 * @date 2025-11-20
 */
public class ActivityEnroll extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 报名记录唯一ID（自增主键） */
    private String enrollId;

    /** 关联活动主表activity.id，标识报名的具体活动 */
    @Excel(name = "关联活动主表activity.id，标识报名的具体活动")
    private String activityId;

    /** 关联用户表user.id，标识报名用户（学生/教职工） */
    @Excel(name = "关联用户表user.id，标识报名用户", readConverterExp = "学=生/教职工")
    private String userId;

    /** 报名用户姓名（冗余存储，提升查询效率） */
    @Excel(name = "报名用户姓名", readConverterExp = "冗=余存储，提升查询效率")
    private String userName;

    /** 用户类型：1-学生 2-教职工 3-校外人员 */
    @Excel(name = "用户类型：1-学生 2-教职工 3-校外人员")
    private Long userType;

    /** 关联院系/部门表department.id，学生填院系、教职工填部门 */
    @Excel(name = "关联院系/部门表department.id，学生填院系、教职工填部门")
    private String departmentId;

    /** 年级（仅学生填写，如"2022级""研一"） */
    @Excel(name = "年级", readConverterExp = "仅=学生填写")
    private String grade;

    /** 学号（学生必填），教职工填工号，校外人员留空 */
    @Excel(name = "学号", readConverterExp = "学=生必填")
    private String studentId;

    /** 联系电话（活动通知、紧急联络用） */
    @Excel(name = "联系电话", readConverterExp = "活=动通知、紧急联络用")
    private String phone;

    /** 邮箱（可选，用于正式通知） */
    @Excel(name = "邮箱", readConverterExp = "可=选，用于正式通知")
    private String email;

    /** 报名状态：1-待审核 2-审核通过 3-审核驳回 4-主动取消 */
    @Excel(name = "报名状态：1-待审核 2-审核通过 3-审核驳回 4-主动取消")
    private Long enrollStatus;

    /** 审核人ID（关联user.id，仅审核状态时非空） */
    @Excel(name = "审核人ID", readConverterExp = "关=联user.id，仅审核状态时非空")
    private String auditUserId;

    /** 审核时间（自动记录） */
    @Excel(name = "审核时间", readConverterExp = "自=动记录")
    private Date auditTime;

    /** 审核备注（如驳回原因："名额已满""不符合报名条件"） */
    @Excel(name = "审核备注", readConverterExp = "如=驳回原因：")
    private String auditRemark;

    /** 报名时间（自动记录，精确到秒） */
    @Excel(name = "报名时间", readConverterExp = "自=动记录，精确到秒")
    private Date enrollTime;

    /** 逻辑删除：0-正常 1-删除（避免物理删除数据） */
    @Excel(name = "逻辑删除：0-正常 1-删除", readConverterExp = "避=免物理删除数据")
    private Long isDeleted;

    private String publisher;
    private String mainImageUrl;
    private String name;
    private String isTop;
    private String checkinStatus;

    public String getCheckinStatus() {
        return checkinStatus;
    }

    public void setCheckinStatus(String checkinStatus) {
        this.checkinStatus = checkinStatus;
    }

    public String getIsTop() {
        return isTop;
    }

    public void setIsTop(String isTop) {
        this.isTop = isTop;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMainImageUrl() {
        return mainImageUrl;
    }

    public void setMainImageUrl(String mainImageUrl) {
        this.mainImageUrl = mainImageUrl;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setEnrollId(String enrollId)
    {
        this.enrollId = enrollId;
    }

    public String getEnrollId()
    {
        return enrollId;
    }

    public void setActivityId(String activityId)
    {
        this.activityId = activityId;
    }

    public String getActivityId()
    {
        return activityId;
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

    public void setDepartmentId(String departmentId)
    {
        this.departmentId = departmentId;
    }

    public String getDepartmentId()
    {
        return departmentId;
    }

    public void setGrade(String grade) 
    {
        this.grade = grade;
    }

    public String getGrade() 
    {
        return grade;
    }

    public void setStudentId(String studentId) 
    {
        this.studentId = studentId;
    }

    public String getStudentId() 
    {
        return studentId;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }

    public void setEnrollStatus(Long enrollStatus) 
    {
        this.enrollStatus = enrollStatus;
    }

    public Long getEnrollStatus() 
    {
        return enrollStatus;
    }

    public void setAuditUserId(String auditUserId)
    {
        this.auditUserId = auditUserId;
    }

    public String getAuditUserId()
    {
        return auditUserId;
    }

    public void setAuditTime(Date auditTime) 
    {
        this.auditTime = auditTime;
    }

    public Date getAuditTime() 
    {
        return auditTime;
    }

    public void setAuditRemark(String auditRemark) 
    {
        this.auditRemark = auditRemark;
    }

    public String getAuditRemark() 
    {
        return auditRemark;
    }

    public void setEnrollTime(Date enrollTime) 
    {
        this.enrollTime = enrollTime;
    }

    public Date getEnrollTime() 
    {
        return enrollTime;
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
            .append("enrollId", getEnrollId())
            .append("activityId", getActivityId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userType", getUserType())
            .append("departmentId", getDepartmentId())
            .append("grade", getGrade())
            .append("studentId", getStudentId())
            .append("phone", getPhone())
            .append("email", getEmail())
            .append("enrollStatus", getEnrollStatus())
            .append("auditUserId", getAuditUserId())
            .append("auditTime", getAuditTime())
            .append("auditRemark", getAuditRemark())
            .append("enrollTime", getEnrollTime())
            .append("remark", getRemark())
            .append("isDeleted", getIsDeleted())
            .toString();
    }
}
