package com.yq.luckdraw.pojo.dto;

import com.yq.luckdraw.pojo.UserAuth;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserAuthDto extends UserAuth implements Serializable {

    /**
     * 权限名
     */
    private String authName;
}
