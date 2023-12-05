package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.AuthMapper;
import com.yq.luckdraw.mapper.UserAuthMapper;
import com.yq.luckdraw.mapper.UserMapper;
import com.yq.luckdraw.pojo.Auth;
import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.UserAuth;
import com.yq.luckdraw.service.AuthService;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.exception.BusinessException;
import com.yq.luckdraw.utils.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    @Autowired
    private AuthMapper authMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserAuthMapper userAuthMapper;


    @Override
    @Cacheable(value = "auth", key = "'select_pager_' + #page +'_'+#size")
    public Pager<Auth> selectByPager(Integer page, Integer size) {
        //构建查询参数
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("page", (page - 1) * size);
        params.put("size", size);

        List<Auth> list = authMapper.selectPager(params);

        //构建分页参数
        Pager<Auth> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(list.size());
        pager.setData(list);
        pager.setTotal(authMapper.selectAllCount());
        return pager;
    }

    @Override
    @CacheEvict(value = "auth", allEntries = true)
    public boolean addAuth(Auth auth) {
        //向s_auth表添加权限
        try{
            if (authMapper.addAuth(auth) < 0) {
                throw new BusinessException(auth.getAuthName() + "权限添加失败");
            }
        }catch (RuntimeException e){
            e.printStackTrace();
            if(e instanceof BusinessException){
                throw new BusinessException(auth.getAuthName() + "权限添加失败");
            }else  if (e.getCause().toString().contains("Duplicate entry")) {
                throw new BusinessException("权限名称已经被使用了");
            } else {
                throw new SystemException("业务繁忙，请稍后重试");
            }
        }

        //向user_auth表添加用户对应当前权限
        List<User> userLists = userMapper.selectLikeMatching(null, null);
        for (User user : userLists) {
            if (auth.getAuthClass() == null || auth.getAuthClass() == 1) {
                //当前权限类型为普通用户权，为所有用户添加当前权限
                userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AUTH_CLASS));
            } else if (auth.getAuthClass() == 2 && "4".equals(user.getUserCategory())) {
                //当前权限类型为admin权限，为admin用户添加当前权限
                userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AUTH_CLASS));
            } else if (auth.getAuthClass() == 3 && "5".equals(user.getUserCategory())) {
                //当前权限类型为root权限，为root用户添加当前权限
                userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AND_GIVE_AUTH_CLASS));
            }
        }
        return true;
    }

    @Override
    @CacheEvict(value = "auth", allEntries = true)
    public boolean deleteByIds(long[] ids) {
        //删除s_auth表权限
        if (authMapper.deleteByIds(ids) < ids.length) {
            throw new BusinessException("权限删除失败");
        }
        //删除当前权限对应用户在user_auth表中权限
        for (long id : ids) {
            userAuthMapper.deleteByAuthId(id);
        }
        return true;
    }

    @Override
    @Cacheable(value = "auth", key = "'select_'+#authName")
    public List<Auth> selectLikeMatching(String authName) {
        return authMapper.selectLikeMatching(authName);
    }

    @Override
    @CacheEvict(value = "auth", allEntries = true)
    public boolean updateById(Auth auth) {
        //修改权限
        try{
            if (authMapper.updateById(auth) < 0) {
                throw new BusinessException(auth.getAuthName() +"权限修改失败");
            }
        }catch (RuntimeException e){
            e.printStackTrace();
            if(e instanceof BusinessException){
                throw new BusinessException(auth.getAuthName() + "权限添加失败");
            }else  if (e.getCause().toString().contains("Duplicate entry")) {
                throw new BusinessException("权限名称已经被使用了(权限id: "+auth.getAuthId()+")");
            } else {
                throw new SystemException("业务繁忙，请稍后重试");
            }
        }

        //修改对应用户权限
        if(auth.getAuthClass()!=null){
            //删除原本权限对应的用户权限
            userAuthMapper.deleteByAuthId(auth.getAuthId());
            //添加权限对应用户权限
            //向user_auth表添加用户对应当前权限
            List<User> userLists = userMapper.selectLikeMatching(null, null);
            for (User user : userLists) {
                if (auth.getAuthClass() == null || auth.getAuthClass() == 1) {
                    //当前权限类型为普通用户权，为所有用户添加当前权限
                    userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AUTH_CLASS));
                } else if (auth.getAuthClass() == 2 && "4".equals(user.getUserCategory())) {
                    //当前权限类型为admin权限，为admin用户添加当前权限
                    userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AUTH_CLASS));
                } else if (auth.getAuthClass() == 3 && "5".equals(user.getUserCategory())) {
                    //当前权限类型为root权限，为root用户添加当前权限
                    userAuthMapper.addUserAuth(new UserAuth(null, user.getUserAccount(), auth.getAuthId(), UserServiceImpl.EXECUTE_AND_GIVE_AUTH_CLASS));
                } else {
                    //添加失败
                    throw new BusinessException("当前无法为" + user.getUserAccount() + "用户赋予权限" + auth.getAuthName());
                }
            }
        }
        return true;
    }
}
