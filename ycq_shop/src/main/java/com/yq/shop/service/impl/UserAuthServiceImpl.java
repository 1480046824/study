package com.yq.shop.service.impl;

import com.yq.shop.mapper.AuthMapper;
import com.yq.shop.mapper.UserAuthMapper;
import com.yq.shop.pojo.Auth;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.UserAuth;
import com.yq.shop.service.UserAuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
//开启事务
@Transactional
@Slf4j
public class UserAuthServiceImpl implements UserAuthService {
    private static final Integer NICKNAME_ROOT = 6;
    private static final Integer[] NICKNAME_USER = {4,3,2,1};
    private static final Integer NICKNAME_ADMIN = 5;
    @Autowired
    private UserAuthMapper userAuthMapper;
    @Autowired
    private AuthMapper authMapper;

    /**
     * 赋予员工权限
     */
    @Override
    public String giveAuth(UserAuth userAuth, List<UserAuth> giveUserAuths) {
        // 检测该账号是否有赋予权限
        List<UserAuth> uas = userAuthMapper.selectAllGiveAuthByAccount(userAuth);

        String s= checkIsAuth(giveUserAuths,uas);
        if(!"true".equals(s)) {
            return s;
        }
//		for (UserAuth giveUserAuth : giveUserAuths) {
//			Long auth_id = giveUserAuth.getAuthId();
//			boolean result = false;
//			for (UserAuth ua : uas) {
//				if (auth_id != null && ua.getAuthId() != null && auth_id.equals(ua.getAuthId())) {
//					result = true;
//					giveUserAuth.setAuthClass(ua.getAuthClass());
//					break;
//				}
//			}
//			if (result == false) {
//				authMapper.selectByAuthId(auth_id);
//				return "该用户没有该权限：" + auth_id;
//			}
//		}
        // 赋予权限
        for (UserAuth giveUserAuth : giveUserAuths) {
            userAuthMapper.addUserAuth(giveUserAuth);
        }
        return "赋予权限成功";
    }

    /**
     * 赋予员工对应身份权限
     */
    @Override
    public String giveBaseAuth(User user) {
        // 获取员工权限身份
        Integer nickname = user.getUserCategory();
        if (nickname == null && user.getUserAccount() == null) {
            return "员工身份信息不完整";
        }
        // 赋予员工对应身份权限
        if (nickname.equals(NICKNAME_ROOT)) {
            // 赋予root权限
            ArrayList<UserAuth> al = new ArrayList<>();
            al.add(new UserAuth(null, user.getUserAccount(), 1L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 2L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 3L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 4L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 5L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 6L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 7L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 8L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 9L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 10L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 11L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 12L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 13L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 13L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 14L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 15L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 16L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 17L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 18L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 19L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 20L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 21L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 22L, 3L));
            for (UserAuth a : al) {
                userAuthMapper.addUserAuth(a);
            }
        } else if (nickname.equals(NICKNAME_ADMIN)) {
            // 赋予admin权限
            ArrayList<UserAuth> al = new ArrayList<>();
            al.add(new UserAuth(null, user.getUserAccount(), 1L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 2L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 3L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 4L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 5L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 6L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 7L, 3L));
            al.add(new UserAuth(null, user.getUserAccount(), 8L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 9L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 10L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 11L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 12L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 13L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 13L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 14L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 15L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 16L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 17L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 18L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 20L, 1L));
            for (UserAuth a : al) {
                userAuthMapper.addUserAuth(a);
            }
        } else {
            // 赋予user权限
            ArrayList<UserAuth> al = new ArrayList<>();
            al.add(new UserAuth(null, user.getUserAccount(), 2L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 6L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 7L, 1L));
            al.add(new UserAuth(null, user.getUserAccount(), 9L, 1L));
            for (UserAuth a : al) {
                userAuthMapper.addUserAuth(a);
            }
        }
        return " 员工获取对应身份权限成功";
    }

    /**
     * 权限校验
     */
    @Override
    public String checkAuth(List<UserAuth> checkAuths) {
        // 根据account获取用户所有权限
        List<UserAuth> uas = userAuthMapper.selectAllByAccount(checkAuths.get(0));
        String s= checkIsAuth(checkAuths,uas);
        if(!"true".equals(s)) {
            return s;
        }
        return "权限验证通过";
    }

    /**
     * 删除权限
     * @param user 用户类
     * @param authIds 删除的所有权限
     * @return 返回true则删除成功，否则删除失败
     */
    @Override
    public boolean deleteAuth(User user, long[] authIds) {
        //删除给定的ids
        if(authIds != null && authIds.length > 0) {
            int i = userAuthMapper.deleteByUAAndAI(user.getUserAccount(), authIds);
            if (i > 0) {
                log.debug("删除给定的ids");
                return true;
            }
        }
        //删除user用户类别对应的权限
        Integer userCategory = user.getUserCategory();
        if(userCategory != null){
            long[] ids = null;
            if(userCategory == 6){
               ids = new long[]{1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 19L, 20L, 21L, 22L};
            }else if(userCategory == 5){
                ids = new long[]{1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 20L};
            }else{
                ids = new long[]{2L,6L,7L,9L};
            }
            int i1 = userAuthMapper.deleteByUAAndAI(user.getUserAccount(), ids);
            if(i1 > 0 ){
                log.debug("删除user用户类别对应的权限成功");
                return true;
            }
        }
        return false;
    }

    /**
     * 检验是否有权限
     * @param checkAuths 检查的用户权限
     * @param uas 用户所有权限
     * @return 有 就返回"true"，反之返回 "该用户没有该权限：" + auth_id
     */
    private String checkIsAuth(List<UserAuth> checkAuths,List<UserAuth> uas) {
        // 检查是否有权限
        for (UserAuth giveUserAuth : checkAuths) {
            Long auth_id = giveUserAuth.getAuthId();
            boolean result = false;
            for (UserAuth ua : uas) {
                if (auth_id != null && ua.getAuthId() != null && auth_id.equals(ua.getAuthId())) {
                    result = true;
                    giveUserAuth.setAuthClass(ua.getAuthClass());
                    break;
                }
            }
            if (result == false) {
                Auth auth = authMapper.selectByAuthId(auth_id);
                return "该用户没有该权限：" +"权限id:"+ auth_id+"  权限名称:"+auth.getAuthName();
            }
        }
        return "true";
    }

}
