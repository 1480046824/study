package com.yq.luckdraw.controller;

import com.yq.luckdraw.commons.RequirePermission;
import com.yq.luckdraw.pojo.Auth;
import com.yq.luckdraw.service.AuthService;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.valid.DataValidate;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.RelationSupport;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @Classname AuthController
 * @Description 权限接口层
 * @Date 2023/11/24 17:04
 * @Created by Administrator
 */
@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {


    @Autowired
    private AuthService authService;
     /**
     * 分页展示权限
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回统一结果处理类(data : 返回分页对象 （ Pager ） ）)
     */
     @RequirePermission({36L})
    @GetMapping("/select/pager")
    public Result selectByPager(@NotNull(message = "当前页码数不能为空") Integer page, @NotNull(message = "当前每页条数不能为空") Integer size){
        return Result.success(authService.selectByPager(page,size));
    }

    /**
     * 添加权限
     * @param auth 权限对象
     * @return 返回统一结果处理类
     */
    @RequirePermission({33L})
    @PostMapping("/add")
    public Result addAuth(@Validated(value = AddGroup.class) @RequestBody Auth auth){
        if(auth.getAuthClass()!= null){
            if(DataValidate.isValidPattern(auth.getAuthClass().toString(),"^[1-3]$"));
        }
        return Result.success(authService.addAuth(auth));
    }

    /**
     * 批量删除权限
     * @param ids 权限id
     * @return 返回统一结果处理类
     */
    @RequirePermission({34L})
    @DeleteMapping("/delete")
    public Result deleteAuth(@NotEmpty(message = "权限id不能为空")@RequestParam long[] ids){
        return Result.success(authService.deleteByIds(ids));
    }

    /**
     * 根据名称模糊匹配
     * @param authName 权限名称
     * @return 返回统一结果处理类
     */
    @RequirePermission({36L})
    @GetMapping("/select/like")
    public Result selectLikeMatching(String authName){
        return Result.success(authService.selectLikeMatching(authName));
    }

    /**
     * 根据权限id修改
     * @param auth 权限对象
     * @return 返回统一结果处理类
     */
    @RequirePermission({35L})
    @PutMapping("/update")
    public Result updateAuth(@Validated(value = UpdateGroup.class) @RequestBody Auth auth){
        //数据校验
        if(!DataValidate.isValidLong(auth.getAuthId())){
            return Result.fail("权限id格式错误(权限id："+auth.getAuthId()+")");
        }
        if(auth.getAuthClass()!= null){
            if(!DataValidate.isValidPattern(auth.getAuthClass().toString(),"^[1-3]$")){
                return Result.fail("权限类别格式错误(权限id："+auth.getAuthId()+")");
            }
        }
        return Result.success(authService.updateById(auth));
    }

    /**
     * 查询所有权限
     */
    @RequirePermission({36L})
    @GetMapping("/select")
    public Result selectAll(){
        return Result.success(authService.selectLikeMatching(null));
    }
}
