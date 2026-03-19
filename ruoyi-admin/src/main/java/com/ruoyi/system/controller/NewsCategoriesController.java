package com.ruoyi.system.controller;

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
import com.ruoyi.system.domain.NewsCategories;
import com.ruoyi.system.service.INewsCategoriesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import static com.ruoyi.common.utils.DateUtils.getNowDate;

/**
 * 新闻分类Controller
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
@RestController
@RequestMapping("/system/categories")
public class NewsCategoriesController extends BaseController
{
    @Autowired
    private INewsCategoriesService newsCategoriesService;

    /**
     * 查询新闻分类列表
     */
//    @PreAuthorize("@ss.hasPermi('system:categories:list')")
    @GetMapping("/list")
    public TableDataInfo list(NewsCategories newsCategories)
    {
        startPage();
        List<NewsCategories> list = newsCategoriesService.selectNewsCategoriesList(newsCategories);
        return getDataTable(list);
    }

    /**
     * 导出新闻分类列表
     */
//    @PreAuthorize("@ss.hasPermi('system:categories:export')")
    @Log(title = "新闻分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NewsCategories newsCategories)
    {
        List<NewsCategories> list = newsCategoriesService.selectNewsCategoriesList(newsCategories);
        ExcelUtil<NewsCategories> util = new ExcelUtil<NewsCategories>(NewsCategories.class);
        util.exportExcel(response, list, "新闻分类数据");
    }

    /**
     * 获取新闻分类详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:categories:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(newsCategoriesService.selectNewsCategoriesById(id));
    }

    /**
     * 新增新闻分类
     */
    @PreAuthorize("@ss.hasPermi('system:categories:add')")
    @Log(title = "新闻分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NewsCategories newsCategories)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        newsCategories.setId(uuid);
        newsCategories.setCreateTime(getNowDate());
        return toAjax(newsCategoriesService.insertNewsCategories(newsCategories));
    }

    /**
     * 修改新闻分类
     */
    @PreAuthorize("@ss.hasPermi('system:categories:edit')")
    @Log(title = "新闻分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NewsCategories newsCategories)
    {
        return toAjax(newsCategoriesService.updateNewsCategories(newsCategories));
    }

    /**
     * 删除新闻分类
     */
    @PreAuthorize("@ss.hasPermi('system:categories:remove')")
    @Log(title = "新闻分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(newsCategoriesService.deleteNewsCategoriesByIds(ids));
    }
}
