package com.ruoyi.util.controller;

import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/util/sys")
public class SysUserIDController {

    @GetMapping("/getID")
    public String getID()
    {
        String ID = SecurityUtils.getUserId().toString();
        return ID;
    }
 }