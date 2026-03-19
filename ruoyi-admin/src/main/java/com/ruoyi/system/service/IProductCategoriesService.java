package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ProductCategories;

/**
 * 药品分类Service接口
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
public interface IProductCategoriesService 
{
    /**
     * 查询药品分类
     * 
     * @param id 药品分类主键
     * @return 药品分类
     */
    public ProductCategories selectProductCategoriesById(String id);

    /**
     * 查询药品分类列表
     * 
     * @param productCategories 药品分类
     * @return 药品分类集合
     */
    public List<ProductCategories> selectProductCategoriesList(ProductCategories productCategories);

    /**
     * 新增药品分类
     * 
     * @param productCategories 药品分类
     * @return 结果
     */
    public int insertProductCategories(ProductCategories productCategories);

    /**
     * 修改药品分类
     * 
     * @param productCategories 药品分类
     * @return 结果
     */
    public int updateProductCategories(ProductCategories productCategories);

    /**
     * 批量删除药品分类
     * 
     * @param ids 需要删除的药品分类主键集合
     * @return 结果
     */
    public int deleteProductCategoriesByIds(String[] ids);

    /**
     * 删除药品分类信息
     * 
     * @param id 药品分类主键
     * @return 结果
     */
    public int deleteProductCategoriesById(String id);
}
