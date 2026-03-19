package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 药品对象 products
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
public class Products extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 药品ID */
    private String id;

    /** 所属分类ID */
    @Excel(name = "所属分类ID")
    private String catId;

    /** 药品名称 */
    @Excel(name = "名称")
    private String name;

    /** 药品描述 */
    @Excel(name = "描述")
    private String description;

    /** 销售价格 */
    @Excel(name = "销售价格")
    private BigDecimal price;

    /** 原价 (划线价) */
    @Excel(name = "原价 (划线价)")
    private BigDecimal originalPrice;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private Long stock;

    /** 销量 */
    @Excel(name = "销量")
    private Long salesVolume;

    /** 主图路径 */
    @Excel(name = "主图路径")
    private String mainImageUrl;

    /** 是否置顶 (0=否,1=是) */
    private Long isTop;

    /** 状态 (0=草稿,1=已发布) */
    @Excel(name = "状态")
    private Long status;

    /** 是否推荐 (0=否,1=是) */
    private Long isRecommend;

    /** 规格选项 (颜色/尺码等) */
    @Excel(name = "规格选项 (颜色/尺码等)")
    private String specOptions;

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Excel(name = "发布人ID")
    private String publisher;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public void setCatId(String catId)
    {
        this.catId = catId;
    }

    public String getCatId() 
    {
        return catId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }

    public void setOriginalPrice(BigDecimal originalPrice) 
    {
        this.originalPrice = originalPrice;
    }

    public BigDecimal getOriginalPrice() 
    {
        return originalPrice;
    }

    public void setStock(Long stock) 
    {
        this.stock = stock;
    }

    public Long getStock() 
    {
        return stock;
    }

    public void setSalesVolume(Long salesVolume) 
    {
        this.salesVolume = salesVolume;
    }

    public Long getSalesVolume() 
    {
        return salesVolume;
    }

    public void setMainImageUrl(String mainImageUrl) 
    {
        this.mainImageUrl = mainImageUrl;
    }

    public String getMainImageUrl() 
    {
        return mainImageUrl;
    }

    public void setIsTop(Long isTop) 
    {
        this.isTop = isTop;
    }

    public Long getIsTop() 
    {
        return isTop;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setIsRecommend(Long isRecommend) 
    {
        this.isRecommend = isRecommend;
    }

    public Long getIsRecommend() 
    {
        return isRecommend;
    }

    public void setSpecOptions(String specOptions) 
    {
        this.specOptions = specOptions;
    }

    public String getSpecOptions() 
    {
        return specOptions;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("catId", getCatId())
            .append("name", getName())
            .append("description", getDescription())
            .append("price", getPrice())
            .append("originalPrice", getOriginalPrice())
            .append("stock", getStock())
            .append("salesVolume", getSalesVolume())
            .append("mainImageUrl", getMainImageUrl())
            .append("isTop", getIsTop())
            .append("status", getStatus())
            .append("isRecommend", getIsRecommend())
            .append("specOptions", getSpecOptions())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("publisher", getPublisher())
            .toString();
    }
}
