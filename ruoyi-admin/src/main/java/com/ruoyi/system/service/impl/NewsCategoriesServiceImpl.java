package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.NewsCategoriesMapper;
import com.ruoyi.system.domain.NewsCategories;
import com.ruoyi.system.service.INewsCategoriesService;

/**
 * 新闻分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
@Service
public class NewsCategoriesServiceImpl implements INewsCategoriesService 
{
    @Autowired
    private NewsCategoriesMapper newsCategoriesMapper;

    /**
     * 查询新闻分类
     * 
     * @param id 新闻分类主键
     * @return 新闻分类
     */
    @Override
    public NewsCategories selectNewsCategoriesById(String id)
    {
        return newsCategoriesMapper.selectNewsCategoriesById(id);
    }

    /**
     * 查询新闻分类列表
     * 
     * @param newsCategories 新闻分类
     * @return 新闻分类
     */
    @Override
    public List<NewsCategories> selectNewsCategoriesList(NewsCategories newsCategories)
    {
        return newsCategoriesMapper.selectNewsCategoriesList(newsCategories);
    }

    /**
     * 新增新闻分类
     * 
     * @param newsCategories 新闻分类
     * @return 结果
     */
    @Override
    public int insertNewsCategories(NewsCategories newsCategories)
    {
        newsCategories.setCreateTime(DateUtils.getNowDate());
        return newsCategoriesMapper.insertNewsCategories(newsCategories);
    }

    /**
     * 修改新闻分类
     * 
     * @param newsCategories 新闻分类
     * @return 结果
     */
    @Override
    public int updateNewsCategories(NewsCategories newsCategories)
    {
        return newsCategoriesMapper.updateNewsCategories(newsCategories);
    }

    /**
     * 批量删除新闻分类
     * 
     * @param ids 需要删除的新闻分类主键
     * @return 结果
     */
    @Override
    public int deleteNewsCategoriesByIds(String[] ids)
    {
        return newsCategoriesMapper.deleteNewsCategoriesByIds(ids);
    }

    /**
     * 删除新闻分类信息
     * 
     * @param id 新闻分类主键
     * @return 结果
     */
    @Override
    public int deleteNewsCategoriesById(String id)
    {
        return newsCategoriesMapper.deleteNewsCategoriesById(id);
    }
}
