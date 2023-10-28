package com.yq.shop.pojo;

import lombok.Data;

/**
 * 用户权限
 * @author Administrator
 *
 */
@Data
public class UserAuth {
 /**
  * 用户权限主键
  */
	private Long userAuthAccount;
	/**
	 * 用户账号
	 */
	private String userAccount;
	/**
	 * 权限id
	 */
	private Long authId;
	/**
	 * 权限类别
	 */
	private Long authClass;

	public UserAuth(){

	}

	public UserAuth(String userAccount, Long authId, Long authClass) {
		this.userAccount = userAccount;
		this.authId = authId;
		this.authClass = authClass;
	}

	public UserAuth(String userAccount, Long authId) {
		this.userAccount = userAccount;
		this.authId = authId;
	}

	public UserAuth(Long userAuthAccount, String userAccount, Long authId, Long authClass) {
		this.userAuthAccount = userAuthAccount;
		this.userAccount = userAccount;
		this.authId = authId;
		this.authClass = authClass;
	}
}
