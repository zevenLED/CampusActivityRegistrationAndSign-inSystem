package com.ruoyi.system.controller;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.SysRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/sys")
public class sysRole {
    @Autowired
    private SysRoleMapper roleMapper;
    @GetMapping("/getRoleID")
    public String getRoleID()
    {
        String roleID = "";
        String ID = SecurityUtils.getUserId().toString();
        long lID = Long.parseLong(ID);
        List<Long> longs = roleMapper.selectRoleListByUserId(lID);
        roleID = longs.get(0).toString();
        return roleID;
    }
}
