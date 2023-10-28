package com.yq.shop.pojo;

import lombok.Data;

/**
 * 权限表
 * @author Administrator
 *
 */
@Data
public class Auth {
/**
 * 权限ID
 */
	private Integer authId;
	/**
	 * 权限名
	 */
	private String authName;
	/**
	 * 权限状态
	 */
	private String authState;


	
}
