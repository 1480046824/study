package com.yq.luckdraw.pojo;


import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.io.Serializable;

/**
 * 权限表
 * @author Administrator
 *
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Auth implements Serializable {
	/**
	 * 权限ID
	 */
	@NotNull(message = "权限id不能为空",groups = {UpdateGroup.ValidateSequence.Validate1.class})
	//@Pattern(message = "权限id格式错误",groups = {UpdateGroup.ValidateSequence.Validate1.class},regexp = "^-?\\d{1,19}$")
	private Long authId;
	/**
	 * 权限名
	 */
	@NotBlank(message = "权限名不能为空",groups = {AddGroup.ValidateSequence.Validate1.class,UpdateGroup.ValidateSequence.Validate1.class})
	private String authName;
	/**
	 * 权限状态
	 */
	@NotBlank(message = "权限状态不能为空",groups = {})
	private boolean authState;

	/**
	 * 权限类别：1普通用户权限 2admin权限 3root权限
	 */
	private Integer authClass;
}
