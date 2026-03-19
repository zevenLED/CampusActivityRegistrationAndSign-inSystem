package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ContactInfoMapper;
import com.ruoyi.system.domain.ContactInfo;
import com.ruoyi.system.service.IContactInfoService;

/**
 * 联系方式Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-09-12
 */
@Service
public class ContactInfoServiceImpl implements IContactInfoService 
{
    @Autowired
    private ContactInfoMapper contactInfoMapper;

    /**
     * 查询联系方式
     * 
     * @param id 联系方式主键
     * @return 联系方式
     */
    @Override
    public ContactInfo selectContactInfoById(String id)
    {
        return contactInfoMapper.selectContactInfoById(id);
    }

    /**
     * 查询联系方式列表
     * 
     * @param contactInfo 联系方式
     * @return 联系方式
     */
    @Override
    public List<ContactInfo> selectContactInfoList(ContactInfo contactInfo)
    {
        return contactInfoMapper.selectContactInfoList(contactInfo);
    }

    /**
     * 新增联系方式
     * 
     * @param contactInfo 联系方式
     * @return 结果
     */
    @Override
    public int insertContactInfo(ContactInfo contactInfo)
    {
        contactInfo.setCreateTime(DateUtils.getNowDate());
        return contactInfoMapper.insertContactInfo(contactInfo);
    }

    /**
     * 修改联系方式
     * 
     * @param contactInfo 联系方式
     * @return 结果
     */
    @Override
    public int updateContactInfo(ContactInfo contactInfo)
    {
        return contactInfoMapper.updateContactInfo(contactInfo);
    }

    /**
     * 批量删除联系方式
     * 
     * @param ids 需要删除的联系方式主键
     * @return 结果
     */
    @Override
    public int deleteContactInfoByIds(String[] ids)
    {
        return contactInfoMapper.deleteContactInfoByIds(ids);
    }

    /**
     * 删除联系方式信息
     * 
     * @param id 联系方式主键
     * @return 结果
     */
    @Override
    public int deleteContactInfoById(String id)
    {
        return contactInfoMapper.deleteContactInfoById(id);
    }
}
