package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.News;

/**
 * 新闻文章Mapper接口
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
public interface NewsMapper 
{
    /**
     * 查询新闻文章
     * 
     * @param id 新闻文章主键
     * @return 新闻文章
     */
    public News selectNewsById(String id);

    /**
     * 查询新闻文章列表
     * 
     * @param news 新闻文章
     * @return 新闻文章集合
     */
    public List<News> selectNewsList(News news);

    /**
     * 新增新闻文章
     * 
     * @param news 新闻文章
     * @return 结果
     */
    public int insertNews(News news);

    /**
     * 修改新闻文章
     * 
     * @param news 新闻文章
     * @return 结果
     */
    public int updateNews(News news);

    /**
     * 删除新闻文章
     * 
     * @param id 新闻文章主键
     * @return 结果
     */
    public int deleteNewsById(String id);

    /**
     * 批量删除新闻文章
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteNewsByIds(String[] ids);
}
