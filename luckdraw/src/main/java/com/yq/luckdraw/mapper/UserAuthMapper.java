package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.UserAuth;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Classname UserAuthMapper
 * @Description 用户权限mapper类
 * @Date 2023/11/24 15:37
 * @Created by Administrator
 */
@Mapper
public interface UserAuthMapper {
    /**
     * 添加用户权限
     * @param userAuth 用户权限对象
     * @return 返回s_auth表修改条数
     */
    int addUserAuth(UserAuth userAuth);

    /**
     * 根据用户账号删除权限
     * @param userAccount 用户账号
     * @return 返回s_auth表修改条数
     */
    int deleteByUserAccount(String userAccount);

    /**
     * 根据权限id删除
     * @param authId 权限id
      * @return 返回s_auth表修改条数
     */
    int deleteByAuthId(long authId);

    /**
     * 根据用户账号和权限chaxun
     * @param userAccount 用户账号
     * @param authId  权限id
     * @return 返回用户权限对象
     */
    UserAuth selectByUserAccountAndAuthId(String userAccount, long authId);

    /**
     * 根据用户用户账号查询
     * @return 返回权限id集合
     */
    List<Long> selectByUserAccount(String userAccount);
}
