package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.Auth;
import com.yq.luckdraw.pojo.Pager;

import java.util.List;

public interface AuthService {
    /**
     * 分页展示权限
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回分页对象
     */
    Pager<Auth> selectByPager(Integer page, Integer size);

    /**
     * 添加权限
     * @param auth 权限对象
     * @return true则添加成功，false则添加失败
     */
    boolean addAuth(Auth auth);

    /**
     * 批量删除权限
     * @param ids 权限id
     * @return true则添加成功，false则添加失败
     */
    boolean deleteByIds(long[] ids);

    /**
     * 根据名称模糊匹配
     * @param authName 权限名称
     * @return 返回权限对象集合
     */
    List<Auth> selectLikeMatching(String authName);

    /**
     * 根据权限id修改
     * @param auth 权限对象
     * @return  true则添加成功，false则添加失败
     */
    boolean updateById(Auth auth);
}
