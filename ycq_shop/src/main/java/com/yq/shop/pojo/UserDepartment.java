package com.yq.shop.pojo;

import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.DeleteGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 用户部门类
 *
 * @author Administrator
 */
@Data
public class UserDepartment {
    /**
     * 用户部门id
     */
    private Long userDepartmentId;
    /**
     * 用户账号
     */
    @NotEmpty(message = "用户账号不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate1.class,
            UpdateGroup.infoValid1.Sequence.Validate1.class,
            SelectGroup.ValidateSequence.Validate1.class,
            SelectGroup.infoValid1.Sequence.Validate1.class
    })
    private String userAccount;
    /**
     * 用户父类(上司)账号
     */
    @NotEmpty(message = "用户父级id不能为空", groups = {SelectGroup.class})
    private String userParentAccount;
    /**
     * 部门职位
     */
    @NotEmpty(message = "部门职位不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,
    UpdateGroup.infoValid1.Sequence.Validate1.class})
    private String userPosition;
    /**
     * 部门id
     */
    @NotNull(message = "部门id不能为空", groups = {DeleteGroup.ValidateSequence.Validate1.class,AddGroup.ValidateSequence.Validate1.class})
    private Long departmentId;
    /**
     * 部门经理
     */
    private String departmentManagerAccount;

    public UserDepartment() {
    }

    public UserDepartment(Long userDepartmentId, String userAccount, String userParentAccount, String userPosition, Long departmentId, String departmentManagerAccount) {
        this.userDepartmentId = userDepartmentId;
        this.userAccount = userAccount;
        this.userParentAccount = userParentAccount;
        this.userPosition = userPosition;
        this.departmentId = departmentId;
        this.departmentManagerAccount = departmentManagerAccount;
    }
}
