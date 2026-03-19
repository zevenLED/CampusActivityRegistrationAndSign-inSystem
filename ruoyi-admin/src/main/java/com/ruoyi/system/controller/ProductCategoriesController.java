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
import com.ruoyi.system.domain.ProductCategories;
import com.ruoyi.system.service.IProductCategoriesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import static com.ruoyi.common.utils.DateUtils.getNowDate;

/**
 * 药品分类Controller
 * 
 * @author ruoyi
 * @date 2025-09-11
 */
@RestController
@RequestMapping("/system/productCategories")
public class ProductCategoriesController extends BaseController
{
    @Autowired
    private IProductCategoriesService productCategoriesService;

    /**
     * 查询药品分类列表
     */
//    @PreAuthorize("@ss.hasPermi('system:productCategories:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductCategories productCategories)
    {
        startPage();
        List<ProductCategories> list = productCategoriesService.selectProductCategoriesList(productCategories);
        return getDataTable(list);
    }

    /**
     * 导出药品分类列表
     */
//    @PreAuthorize("@ss.hasPermi('system:productCategories:export')")
    @Log(title = "药品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductCategories productCategories)
    {
        List<ProductCategories> list = productCategoriesService.selectProductCategoriesList(productCategories);
        ExcelUtil<ProductCategories> util = new ExcelUtil<ProductCategories>(ProductCategories.class);
        util.exportExcel(response, list, "药品分类数据");
    }

    /**
     * 获取药品分类详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:productCategories:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(productCategoriesService.selectProductCategoriesById(id));
    }

    /**
     * 新增药品分类
     */
    @PreAuthorize("@ss.hasPermi('system:productCategories:add')")
    @Log(title = "药品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductCategories productCategories)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        productCategories.setId(uuid);
        productCategories.setCreateTime(getNowDate());
        return toAjax(productCategoriesService.insertProductCategories(productCategories));
    }

    /**
     * 修改药品分类
     */
    @PreAuthorize("@ss.hasPermi('system:productCategories:edit')")
    @Log(title = "药品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductCategories productCategories)
    {
        return toAjax(productCategoriesService.updateProductCategories(productCategories));
    }

    /**
     * 删除药品分类
     */
    @PreAuthorize("@ss.hasPermi('system:productCategories:remove')")
    @Log(title = "药品分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(productCategoriesService.deleteProductCategoriesByIds(ids));
    }
}
