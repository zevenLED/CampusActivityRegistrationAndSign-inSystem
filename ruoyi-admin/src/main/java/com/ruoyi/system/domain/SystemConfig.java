package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 系统配置对象 system_config
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
public class SystemConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 系统id */
    private String id;

    /** 系统名称 */
    @Excel(name = "系统名称")
    private String name;

    /** 系统备案号 */
    @Excel(name = "系统备案号")
    private String recordNumber;

    /** 版权信息 */
    @Excel(name = "版权信息")
    private String copyrightInfo;

    /** 轮播图路径 */
    @Excel(name = "轮播图路径")
    private String carouselChartUrl;

    /** logo路径 */
    @Excel(name = "logo路径")
    private String logoUrl;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setRecordNumber(String recordNumber) 
    {
        this.recordNumber = recordNumber;
    }

    public String getRecordNumber() 
    {
        return recordNumber;
    }

    public void setCopyrightInfo(String copyrightInfo) 
    {
        this.copyrightInfo = copyrightInfo;
    }

    public String getCopyrightInfo() 
    {
        return copyrightInfo;
    }

    public void setCarouselChartUrl(String carouselChartUrl) 
    {
        this.carouselChartUrl = carouselChartUrl;
    }

    public String getCarouselChartUrl() 
    {
        return carouselChartUrl;
    }

    public void setLogoUrl(String logoUrl) 
    {
        this.logoUrl = logoUrl;
    }

    public String getLogoUrl() 
    {
        return logoUrl;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("recordNumber", getRecordNumber())
            .append("copyrightInfo", getCopyrightInfo())
            .append("carouselChartUrl", getCarouselChartUrl())
            .append("logoUrl", getLogoUrl())
            .toString();
    }
}
