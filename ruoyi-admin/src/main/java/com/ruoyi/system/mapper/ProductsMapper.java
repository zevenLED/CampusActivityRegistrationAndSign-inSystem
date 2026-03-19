package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Products;

/**
 * 药品Mapper接口
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
public interface ProductsMapper 
{
    /**
     * 查询药品
     * 
     * @param id 药品主键
     * @return 药品
     */
    public Products selectProductsById(String id);

    /**
     * 查询药品列表
     * 
     * @param products 药品
     * @return 药品集合
     */
    public List<Products> selectProductsList(Products products);

    /**
     * 新增药品
     * 
     * @param products 药品
     * @return 结果
     */
    public int insertProducts(Products products);

    /**
     * 修改药品
     * 
     * @param products 药品
     * @return 结果
     */
    public int updateProducts(Products products);

    /**
     * 删除药品
     * 
     * @param id 药品主键
     * @return 结果
     */
    public int deleteProductsById(String id);

    /**
     * 批量删除药品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductsByIds(String[] ids);
}
