package com.yq.shop.mapper;


import com.yq.shop.pojo.Auth;
import org.apache.ibatis.annotations.ConstructorArgs;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.cache.annotation.Cacheable;

@Mapper
public interface AuthMapper {
	/**
	 * 根据auth_id查询
	 */
	@Cacheable(value = "auth",key = "auth_+#authId")
	Auth selectByAuthId(Long authId);
}
