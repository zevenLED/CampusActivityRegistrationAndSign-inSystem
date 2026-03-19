package com.ruoyi.system.controller;

import java.util.List;
import java.util.UUID;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.ActivityCheckin;
import com.ruoyi.system.domain.Products;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.service.IActivityCheckinService;
import com.ruoyi.system.service.IProductsService;
import org.apache.commons.lang3.ObjectUtils;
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
import com.ruoyi.system.domain.ActivityEnroll;
import com.ruoyi.system.service.IActivityEnrollService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果Controller
 * 
 * @author zeven
 * @date 2025-11-20
 */
@RestController
@RequestMapping("/enroll/enroll")
public class ActivityEnrollController extends BaseController
{
    @Autowired
    private IActivityEnrollService activityEnrollService;
    @Autowired
    private SysRoleMapper roleMapper;
    @Autowired
    private IProductsService productsService;
    @Autowired
    private IActivityCheckinService activityCheckinService;
    /**
     * 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表
     */
//    @PreAuthorize("@ss.hasPermi('enroll:enroll:list')")
    @GetMapping("/list")
    public TableDataInfo list(ActivityEnroll activityEnroll)
    {
        startPage();
        List<ActivityEnroll> list = activityEnrollService.selectActivityEnrollList(activityEnroll);
        return getDataTable(list);
    }


    /**
     * 查询报名审核
     */
//    @PreAuthorize("@ss.hasPermi('enroll:enroll:list')")
    @GetMapping("/listByPublisherId")
    public TableDataInfo listByPublisherId(ActivityEnroll activityEnroll)
    {
        startPage();
        List<ActivityEnroll> list = activityEnrollService.selectActivityEnrollListByPublisherId(activityEnroll);
        return getDataTable(list);
    }

    /**
     * 查询报名审核
     */
//    @PreAuthorize("@ss.hasPermi('enroll:enroll:list')")
    @GetMapping("/listByAdminAndUser")
    public TableDataInfo listByAdminAndUser(ActivityEnroll activityEnroll)
    {
        startPage();
        if (ObjectUtils.isNotEmpty(activityEnroll.getUserId())){
            String userIdStr = activityEnroll.getUserId();
            long userId = 0L;
            try {
                userId = Long.parseLong(userIdStr);
            } catch (NumberFormatException e) {
                // 处理转换失败的情况（如字符串为空、非数字等）
                System.err.println("用户ID转换失败：" + e.getMessage());
                // 可设置默认值或抛出业务异常
            }
            List<Long> longs = roleMapper.selectRoleListByUserId(userId);
            Long l = longs.get(0);
            String roleID = l.toString();
            if ("1".equals(roleID)||"100".equals(roleID) ){
                Products products = new Products();
                products.setPublisher(userIdStr);
                List<Products> list = productsService.selectProductsList(products);
                return getDataTable(list);
            }else {
                activityEnroll.setPublisher(null);

            }
        }
        List<ActivityEnroll> list = activityEnrollService.selectActivityEnrollListByPublisherId(activityEnroll);
        return getDataTable(list);
    }

    /**
     * 导出学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表
     */
    @PreAuthorize("@ss.hasPermi('enroll:enroll:export')")
    @Log(title = "学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ActivityEnroll activityEnroll)
    {
        List<ActivityEnroll> list = activityEnrollService.selectActivityEnrollList(activityEnroll);
        ExcelUtil<ActivityEnroll> util = new ExcelUtil<ActivityEnroll>(ActivityEnroll.class);
        util.exportExcel(response, list, "学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果数据");
    }

    /**
     * 获取学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果详细信息
     */
    @PreAuthorize("@ss.hasPermi('enroll:enroll:query')")
    @GetMapping(value = "/{enrollId}")
    public AjaxResult getInfo(@PathVariable("enrollId") Long enrollId)
    {
        return success(activityEnrollService.selectActivityEnrollByEnrollId(enrollId));
    }

    /**
     * 新增学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
//    @PreAuthorize("@ss.hasPermi('enroll:enroll:add')")
    @Log(title = "学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ActivityEnroll activityEnroll)
    {
        // 检查用户是否已经报名
        boolean hasEnrolled = activityEnrollService.selectActivityEnrollByUserId(activityEnroll) > 0;

        if (hasEnrolled) {
            // 如果已经报名，返回重复报名的错误信息
            return error("请勿重复报名");
        }

        // 如果没有报名，执行报名操作
        String uuid = UUID.randomUUID().toString().replace("-", "");
        activityEnroll.setEnrollId(uuid);
        activityEnroll.setEnrollStatus(1L);
        Products products=new Products();
        products.setId(activityEnroll.getActivityId());
        Products newPro = productsService.selectProductsById(products.getId());
        products.setSalesVolume(newPro.getSalesVolume()+1L);
        AjaxResult ajax = toAjax(activityEnrollService.insertActivityEnroll(activityEnroll));
        if (ajax.isSuccess()){
            toAjax(productsService.updateProducts(products));
        }else {
            return error("报名有误，待修复！");
        }
        return success("报名成功！");
    }

    /**
     * 修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
//    @PreAuthorize("@ss.hasPermi('enroll:enroll:edit')")
    @Log(title = "学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ActivityEnroll activityEnroll)
    {
        if (activityEnroll.getEnrollStatus().equals(3L)||activityEnroll.getEnrollStatus().equals(4L)){
            String[] enrollIds= new String[]{activityEnroll.getEnrollId()};
            return toAjax(activityEnrollService.deleteActivityEnrollByEnrollIds(enrollIds));
        }
        return toAjax(activityEnrollService.updateActivityEnroll(activityEnroll));
    }

    /**
     * 删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
     */
    @PreAuthorize("@ss.hasPermi('enroll:enroll:remove')")
    @Log(title = "学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果", businessType = BusinessType.DELETE)
	@DeleteMapping("/{enrollIds}")
    public AjaxResult remove(@PathVariable String[] enrollIds)
    {
        return toAjax(activityEnrollService.deleteActivityEnrollByEnrollIds(enrollIds));
    }
}
