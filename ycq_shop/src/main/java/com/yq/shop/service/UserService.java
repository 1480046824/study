package com.yq.shop.service;

import com.yq.shop.pojo.Pager;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.dto.UserDto;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;


public interface UserService {
    /**
     * 分页查询
     * @param page 当前页码数
     * @param size 每页大小
     * @return 返回分页对象
     */
    Pager findByUserPager(Integer page, Integer size);

    /**
     * 用户注册
     * @param user 用户类
     * @return 返回提示信息
     * @throws Exception
     */
    String register(User user) throws Exception;

    /**
     * 普通用户登录
     *
     * @return
     */
    String login(User user);

    /**
     * 用户信息认证1
     *
     * @return
     */
    boolean infoAuthentication1(UserDto userDto);

    /**
     * 用户信息认证2
     *
     * @return
     */
    boolean infoAuthentication2(UserDto userDto);

    /**
     * 用户信息认证3
     *
     * @return
     */
    boolean infoAuthentication3(UserDto userDto);

    /**
     * 用户信息认证4
     *
     * @return
     */
    boolean infoAuthentication4(UserDto userDto);

    /**
     * 用户信息认证5
     *
     * @return
     */
    boolean infoAuthentication5(UserDto userDto);


    /**
     * 用户更新信息
     */
    boolean updateInfo(User user, Object code);

    /**
     * 查询用户信息
     */
    User selectUser(UserDto user);
}
