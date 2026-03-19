package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.NewsCategories;

/**
 * 新闻分类Service接口
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
public interface INewsCategoriesService 
{
    /**
     * 查询新闻分类
     * 
     * @param id 新闻分类主键
     * @return 新闻分类
     */
    public NewsCategories selectNewsCategoriesById(String id);

    /**
     * 查询新闻分类列表
     * 
     * @param newsCategories 新闻分类
     * @return 新闻分类集合
     */
    public List<NewsCategories> selectNewsCategoriesList(NewsCategories newsCategories);

    /**
     * 新增新闻分类
     * 
     * @param newsCategories 新闻分类
     * @return 结果
     */
    public int insertNewsCategories(NewsCategories newsCategories);

    /**
     * 修改新闻分类
     * 
     * @param newsCategories 新闻分类
     * @return 结果
     */
    public int updateNewsCategories(NewsCategories newsCategories);

    /**
     * 批量删除新闻分类
     * 
     * @param ids 需要删除的新闻分类主键集合
     * @return 结果
     */
    public int deleteNewsCategoriesByIds(String[] ids);

    /**
     * 删除新闻分类信息
     * 
     * @param id 新闻分类主键
     * @return 结果
     */
    public int deleteNewsCategoriesById(String id);
}
