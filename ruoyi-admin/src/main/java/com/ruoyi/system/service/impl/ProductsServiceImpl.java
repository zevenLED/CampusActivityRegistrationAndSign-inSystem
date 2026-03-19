package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ProductsMapper;
import com.ruoyi.system.domain.Products;
import com.ruoyi.system.service.IProductsService;

/**
 * 药品Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
@Service
public class ProductsServiceImpl implements IProductsService 
{
    @Autowired
    private ProductsMapper productsMapper;

    /**
     * 查询药品
     * 
     * @param id 药品主键
     * @return 药品
     */
    @Override
    public Products selectProductsById(String id)
    {
        return productsMapper.selectProductsById(id);
    }

    /**
     * 查询药品列表
     * 
     * @param products 药品
     * @return 药品
     */
    @Override
    public List<Products> selectProductsList(Products products)
    {
        return productsMapper.selectProductsList(products);
    }

    /**
     * 新增药品
     * 
     * @param products 药品
     * @return 结果
     */
    @Override
    public int insertProducts(Products products)
    {
        products.setCreateTime(DateUtils.getNowDate());
        return productsMapper.insertProducts(products);
    }

    /**
     * 修改药品
     * 
     * @param products 药品
     * @return 结果
     */
    @Override
    public int updateProducts(Products products)
    {
        products.setUpdateTime(DateUtils.getNowDate());
        return productsMapper.updateProducts(products);
    }

    /**
     * 批量删除药品
     * 
     * @param ids 需要删除的药品主键
     * @return 结果
     */
    @Override
    public int deleteProductsByIds(String[] ids)
    {
        return productsMapper.deleteProductsByIds(ids);
    }

    /**
     * 删除药品信息
     * 
     * @param id 药品主键
     * @return 结果
     */
    @Override
    public int deleteProductsById(String id)
    {
        return productsMapper.deleteProductsById(id);
    }
}
