package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ContactInfo;

/**
 * 联系方式Mapper接口
 * 
 * @author ruoyi
 * @date 2025-09-12
 */
public interface ContactInfoMapper 
{
    /**
     * 查询联系方式
     * 
     * @param id 联系方式主键
     * @return 联系方式
     */
    public ContactInfo selectContactInfoById(String id);

    /**
     * 查询联系方式列表
     * 
     * @param contactInfo 联系方式
     * @return 联系方式集合
     */
    public List<ContactInfo> selectContactInfoList(ContactInfo contactInfo);

    /**
     * 新增联系方式
     * 
     * @param contactInfo 联系方式
     * @return 结果
     */
    public int insertContactInfo(ContactInfo contactInfo);

    /**
     * 修改联系方式
     * 
     * @param contactInfo 联系方式
     * @return 结果
     */
    public int updateContactInfo(ContactInfo contactInfo);

    /**
     * 删除联系方式
     * 
     * @param id 联系方式主键
     * @return 结果
     */
    public int deleteContactInfoById(String id);

    /**
     * 批量删除联系方式
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContactInfoByIds(String[] ids);
}
