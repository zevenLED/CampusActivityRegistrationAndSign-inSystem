package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ProductCategoriesMapper;
import com.ruoyi.system.domain.ProductCategories;
import com.ruoyi.system.service.IProductCategoriesService;

/**
 * 药品分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
@Service
public class ProductCategoriesServiceImpl implements IProductCategoriesService 
{
    @Autowired
    private ProductCategoriesMapper productCategoriesMapper;

    /**
     * 查询药品分类
     * 
     * @param id 药品分类主键
     * @return 药品分类
     */
    @Override
    public ProductCategories selectProductCategoriesById(String id)
    {
        return productCategoriesMapper.selectProductCategoriesById(id);
    }

    /**
     * 查询药品分类列表
     * 
     * @param productCategories 药品分类
     * @return 药品分类
     */
    @Override
    public List<ProductCategories> selectProductCategoriesList(ProductCategories productCategories)
    {
        return productCategoriesMapper.selectProductCategoriesList(productCategories);
    }

    /**
     * 新增药品分类
     * 
     * @param productCategories 药品分类
     * @return 结果
     */
    @Override
    public int insertProductCategories(ProductCategories productCategories)
    {
        productCategories.setCreateTime(DateUtils.getNowDate());
        return productCategoriesMapper.insertProductCategories(productCategories);
    }

    /**
     * 修改药品分类
     * 
     * @param productCategories 药品分类
     * @return 结果
     */
    @Override
    public int updateProductCategories(ProductCategories productCategories)
    {
        return productCategoriesMapper.updateProductCategories(productCategories);
    }

    /**
     * 批量删除药品分类
     * 
     * @param ids 需要删除的药品分类主键
     * @return 结果
     */
    @Override
    public int deleteProductCategoriesByIds(String[] ids)
    {
        return productCategoriesMapper.deleteProductCategoriesByIds(ids);
    }

    /**
     * 删除药品分类信息
     * 
     * @param id 药品分类主键
     * @return 结果
     */
    @Override
    public int deleteProductCategoriesById(String id)
    {
        return productCategoriesMapper.deleteProductCategoriesById(id);
    }
}
