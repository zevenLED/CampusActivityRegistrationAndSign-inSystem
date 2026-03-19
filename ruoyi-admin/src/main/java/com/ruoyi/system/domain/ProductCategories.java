package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 药品分类对象 product_categories
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
public class ProductCategories extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 分类ID */
    private String id;

    /** 分类名称 */
    @Excel(name = "分类名称")
    private String name;

    /** 分类图片路径 */
    @Excel(name = "分类图片路径")
    private String imageUrl;

    /** 排序序号 */
    @Excel(name = "排序序号")
    private Long sortOrder;

    /** 是否置顶 (0=否,1=是) */
    @Excel(name = "是否置顶 (0=否,1=是)")
    private Long isTop;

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

    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }

    public void setSortOrder(Long sortOrder) 
    {
        this.sortOrder = sortOrder;
    }

    public Long getSortOrder() 
    {
        return sortOrder;
    }

    public void setIsTop(Long isTop) 
    {
        this.isTop = isTop;
    }

    public Long getIsTop() 
    {
        return isTop;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("imageUrl", getImageUrl())
            .append("sortOrder", getSortOrder())
            .append("isTop", getIsTop())
            .append("createTime", getCreateTime())
            .toString();
    }
}
