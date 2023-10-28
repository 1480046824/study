package com.yq.shop.mapper;

import com.yq.shop.pojo.UserAuth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;


@Mapper
public interface UserAuthMapper {
	/**
	 * 根据账号查询用户所有赋予权限
	 */
	@Cacheable(value = "userAuth",key = "userGiveAuth_+#userAuth.authId")
	public List<UserAuth> selectAllGiveAuthByAccount(UserAuth userAuth);
	/**
	 * 根据账号赋予权限
	 */
	@CacheEvict(value = "userAuth",key = "userGiveAuth_+#userAuth.authId")
	public int addUserAuth(UserAuth userAuth);
	/**
	 * 据账号查询用户所有权限
	 */
	@Cacheable(value = "userAuth",key = "userAuth_+#userAuth.userAccount")
	public List<UserAuth> selectAllByAccount(UserAuth userAuth);
	/**
	 * 根据用户账号和权限id删除权限
	 */
	@CacheEvict(value = "userAuth",key = "userAuth_+#userAccount")
	int deleteByUAAndAI(@Param("userAccount") String userAccount,@Param("list") long[] authIds);
}
