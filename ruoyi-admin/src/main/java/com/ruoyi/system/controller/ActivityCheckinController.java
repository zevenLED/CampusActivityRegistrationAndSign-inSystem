package com.ruoyi.system.controller;

import java.util.List;
import java.util.UUID;
import javax.servlet.http.HttpServletResponse;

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
import com.ruoyi.system.domain.ActivityCheckin;
import com.ruoyi.system.service.IActivityCheckinService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式Controller
 * 
 * @author zeven
 * @date 2025-11-20
 */
@RestController
@RequestMapping("/checkin/checkin")
public class ActivityCheckinController extends BaseController
{
    @Autowired
    private IActivityCheckinService activityCheckinService;

    /**
     * 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表
     */
    @PreAuthorize("@ss.hasPermi('checkin:checkin:list')")
    @GetMapping("/list")
    public TableDataInfo list(ActivityCheckin activityCheckin)
    {
        startPage();
        List<ActivityCheckin> list = activityCheckinService.selectActivityCheckinList(activityCheckin);
        return getDataTable(list);
    }

    /**
     * 导出学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表
     */
    @PreAuthorize("@ss.hasPermi('checkin:checkin:export')")
    @Log(title = "学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ActivityCheckin activityCheckin)
    {
        List<ActivityCheckin> list = activityCheckinService.selectActivityCheckinList(activityCheckin);
        ExcelUtil<ActivityCheckin> util = new ExcelUtil<ActivityCheckin>(ActivityCheckin.class);
        util.exportExcel(response, list, "学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式数据");
    }

    /**
     * 获取学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式详细信息
     */
    @PreAuthorize("@ss.hasPermi('checkin:checkin:query')")
    @GetMapping(value = "/{checkinId}")
    public AjaxResult getInfo(@PathVariable("checkinId") String checkinId)
    {
        return success(activityCheckinService.selectActivityCheckinByCheckinId(checkinId));
    }

    /**
     * 新增学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
//    @PreAuthorize("@ss.hasPermi('checkin:checkin:add')")
    @Log(title = "学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ActivityCheckin activityCheckin)
    {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        activityCheckin.setCheckinId(uuid);
        List<ActivityCheckin> activityCheckinNew = activityCheckinService.selectActivityCheckinNotRepeat(activityCheckin);
        if (ObjectUtils.isNotEmpty(activityCheckinNew)){
            return error("您已有签到表单，无法重复签到");
        }
        return toAjax(activityCheckinService.insertActivityCheckin(activityCheckin));
    }

    /**
     * 修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
    @PreAuthorize("@ss.hasPermi('checkin:checkin:edit')")
    @Log(title = "学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ActivityCheckin activityCheckin)
    {
        return toAjax(activityCheckinService.updateActivityCheckin(activityCheckin));
    }

    /**
     * 删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
     */
    @PreAuthorize("@ss.hasPermi('checkin:checkin:remove')")
    @Log(title = "学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式", businessType = BusinessType.DELETE)
	@DeleteMapping("/{checkinIds}")
    public AjaxResult remove(@PathVariable Long[] checkinIds)
    {
        return toAjax(activityCheckinService.deleteActivityCheckinByCheckinIds(checkinIds));
    }
}
