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
import com.ruoyi.system.domain.ContactInfo;
import com.ruoyi.system.service.IContactInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import static com.ruoyi.common.utils.DateUtils.getNowDate;

/**
 * 联系方式Controller
 * 
 * @author ruoyi
 * @date 2025-09-12
 */
@RestController
@RequestMapping("/system/info")
public class ContactInfoController extends BaseController
{
    @Autowired
    private IContactInfoService contactInfoService;

    /**
     * 查询联系方式列表
     */
//    @PreAuthorize("@ss.hasPermi('system:info:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContactInfo contactInfo)
    {
        startPage();
        List<ContactInfo> list = contactInfoService.selectContactInfoList(contactInfo);
        return getDataTable(list);
    }

    /**
     * 导出联系方式列表
     */
//    @PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "联系方式", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContactInfo contactInfo)
    {
        List<ContactInfo> list = contactInfoService.selectContactInfoList(contactInfo);
        ExcelUtil<ContactInfo> util = new ExcelUtil<ContactInfo>(ContactInfo.class);
        util.exportExcel(response, list, "联系方式数据");
    }

    /**
     * 获取联系方式详细信息
     */
//    @PreAuthorize("@ss.hasPermi('system:info:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(contactInfoService.selectContactInfoById(id));
    }

    /**
     * 新增联系方式
     */
    @PreAuthorize("@ss.hasPermi('system:info:add')")
    @Log(title = "联系方式", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContactInfo contactInfo)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        contactInfo.setId(uuid);
        contactInfo.setCreateTime(getNowDate());
        return toAjax(contactInfoService.insertContactInfo(contactInfo));
    }

    /**
     * 修改联系方式
     */
    @PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Log(title = "联系方式", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContactInfo contactInfo)
    {
        return toAjax(contactInfoService.updateContactInfo(contactInfo));
    }

    /**
     * 删除联系方式
     */
    @PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "联系方式", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(contactInfoService.deleteContactInfoByIds(ids));
    }
}
