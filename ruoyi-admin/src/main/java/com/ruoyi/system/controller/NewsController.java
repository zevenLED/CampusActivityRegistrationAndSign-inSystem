package com.ruoyi.system.controller;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.News;
import com.ruoyi.system.service.INewsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 新闻文章Controller
 * 
 * @author ruoyi
 * @date 2025-09-14
 */
@RestController
@RequestMapping("/system/news")
public class NewsController extends BaseController
{
    @Autowired
    private INewsService newsService;

    /**
     * 查询新闻文章列表
     */
//    @PreAuthorize("@ss.hasPermi('system:news:list')")
    @GetMapping("/list")
    public TableDataInfo list(News news)
    {
        startPage();
        List<News> list = newsService.selectNewsList(news);
        return getDataTable(list);
    }

    /**
     * 导出新闻文章列表
     */
//    @PreAuthorize("@ss.hasPermi('system:news:export')")
    @Log(title = "新闻文章", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, News news)
    {
        List<News> list = newsService.selectNewsList(news);
        ExcelUtil<News> util = new ExcelUtil<News>(News.class);
        util.exportExcel(response, list, "新闻文章数据");
    }

    /**
     * 获取新闻文章详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:news:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        News news = newsService.selectNewsById(id);
        long num = news.getViewCount() + 1;
        news.setViewCount(num);
        newsService.updateNews(news);
        return success(newsService.selectNewsById(id));
    }

    /**
     * 新增新闻文章
     */
    @PreAuthorize("@ss.hasPermi('system:news:add')")
    @Log(title = "新闻文章", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody News news)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        news.setId(uuid);
        news.setPublishTime(new Date());
        if (news.getViewCount() == null) {
            news.setViewCount(0L);
        }
        return toAjax(newsService.insertNews(news));
    }

    /**
     * 修改新闻文章
     */
    @PreAuthorize("@ss.hasPermi('system:news:edit')")
    @Log(title = "新闻文章", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody News news)
    {
        news.setUpdateTime(new Date());
        return toAjax(newsService.updateNews(news));
    }

    /**
     * 删除新闻文章
     */
    @PreAuthorize("@ss.hasPermi('system:news:remove')")
    @Log(title = "新闻文章", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(newsService.deleteNewsByIds(ids));
    }
}
