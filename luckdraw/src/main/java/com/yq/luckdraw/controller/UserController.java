package com.yq.luckdraw.controller;

import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.UserSession;
import com.yq.luckdraw.utils.valid.DataValidate;
import com.yq.luckdraw.utils.valid.group.SelectGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;

/**
 * @Classname UserController
 * @Description 用户接口类
 * @Date 2023/10/30 10:24
 * @Created by Administrator
 */
@RestController
@RequestMapping("/user")
@Validated
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PrizeService prizeService;

    /**
     * 用户登录接口
     *
     * @param user 用户类
     * @return 返回统一结果处理类
     */
    @PostMapping("/login")
    public Result login(@Validated(SelectGroup.class) @RequestBody User user, HttpServletRequest request) {
        if (!userService.login(user, request)) {
            return Result.fail("登录失败");
        }
        return Result.success(null);
    }

    /**
     * 用户退出
     *
     * @param userAccount 用户账号
     * @return 返回统一结果处理类
     */
    @GetMapping("/logout")
    public Result logout(@NotBlank(message = "用户账号不能为空") String userAccount) {
        UserSession.removeAttribute(userAccount);
        return Result.success(null);
    }

    /**
     * 用户抽奖
     *
     * @param user 用户类
     * @return 返回统一结果处理类(data : 抽中的奖品对象 （ Prize类 ）)
     */
    @PostMapping("/luckdraw")
    @ApiOperation("用户抽奖接口")
    public Result luckDraw(@Validated(SelectGroup.infoValid1.class) @RequestBody User user,HttpServletRequest request) {
        //给user设置userCategory属性
        User userAccount = (User) UserSession.getAttribute(request.getHeader("Access-Token"));
        User user1 = userService.selectByUserAccount(userAccount.getUserAccount());
        user.setUserCategory(user1.getUserCategory());
        //根据用户账号查询对应用户对象
        Prize prize = userService.luckDraw(user);
        if (prize == null) {
            return Result.fail("抽奖失败");
        }
        return Result.success(prize);
    }

    /**
     * 用户更新
     *
     * @param user 用户对象
     * @return 返回统一结果处理类
     */
    @PutMapping("/update")
    public Result updateUser(@Validated(UpdateGroup.class) @RequestBody User user) {
        //数据校验
        if (user.getEmail() != null && "".equals(user.getEmail())) {
            if (!DataValidate.isValidEmail(user.getEmail())) {
                return Result.fail("邮箱格式错误");
            }
            ;
        }
        if (user.getPassword() != null && "".equals(user.getPassword())) {
            if (!DataValidate.isValidPassword(user.getPassword())) {
                return Result.fail("密码格式错误");
            }
        }
        if (user.getIphoneNum() != null && "".equals(user.getIphoneNum())) {
            if (!DataValidate.isValidIphoneNum(user.getIphoneNum())) {
                return Result.fail("手机号格式错误");
            }
        }
        if (user.getUserCategory() != null && "".equals(user.getUserCategory())) {
            if (!DataValidate.isValidPattern(user.getUserCategory(), "^(?:[1-3](?:\\.\\d+)?|\\d)$")) {
                return Result.fail("用户类别格式错误");
            }
        }

        //用户更新
        if (!userService.updateByUserAccount(user)) {
            return Result.fail("用户更新失败");
        }
        return Result.success("");
    }

    /**
     * 根据用户账号查询对应所有奖品
     *
     * @return 返回统一结果处理类
     */
    @GetMapping("/select/userAccount")
    public Result selectPrizeDtoByUser(HttpServletRequest request) {
        //根据用户账号查询对应用户对象
        User userAccount = (User) UserSession.getAttribute(request.getHeader("Access-Token"));
        User user = userService.selectByUserAccount(userAccount.getUserAccount());
        //根据用户类别查询对应所有奖品
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setUserCategory(user.getUserCategory());
        return Result.success(prizeService.selectLikeMatching(prizeDto));
    }
}
