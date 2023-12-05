package com.yq.luckdraw.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 用户权限
 * @author Administrator
 *
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAuth implements Serializable {
    /**
     * 用户权限主键
     */
    @NotNull(message = "用户权限id不能为空", groups = {})
    private Long userAuthAccount;
    /**
     * 用户账号
     */
    @NotBlank(message = "用户账号不能为空", groups = {})
    private String userAccount;
    /**
     * 权限id
     */
    @NotNull(message = "权限id不能为空", groups = {})
    private Long authId;
    /**
     * 用户权限类别1（执行权）2赋予权3执行和赋予权
     */
    @NotNull(message = "用户权限类别不能为空", groups = {})
    private Long userAuthClass;

}