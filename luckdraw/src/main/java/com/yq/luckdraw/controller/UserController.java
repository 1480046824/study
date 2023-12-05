package com.yq.luckdraw.controller;

import com.yq.luckdraw.commons.RequirePermission;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.service.UserAuthService;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.AutoLogout;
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
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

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
    @Autowired
    private UserAuthService userAuthService;

    /**
     * 用户登录接口
     *
     * @param user 用户类
     * @return 返回统一结果处理类
     */
    @PostMapping("/login")
    public Result login(@Validated(SelectGroup.class) @RequestBody User user, HttpServletRequest request) {
        //记录用户操作
        AutoLogout.userPerformedOperation(user.getUserAccount());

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
    public Result luckDraw(@Validated(SelectGroup.infoValid1.class) @RequestBody User user, HttpServletRequest request) {
        //给user设置userCategory属性
        User userAccount = (User) UserSession.getAttribute(request.getHeader("Access-Token"));
        User user1 = userService.selectByUserAccount(userAccount.getUserAccount());
        user.setUserCategory(user1.getUserCategory());
        user.setUserAccount(user1.getUserAccount());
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
    @RequirePermission({26L})
    @PutMapping("/update")
    public Result updateUser(@Validated(UpdateGroup.class) @RequestBody User user, HttpServletRequest request) {
        //数据校验
        if (user.getEmail() != null && !"".equals(user.getEmail())) {
            if (!DataValidate.isValidEmail(user.getEmail())) {
                return Result.fail("邮箱格式错误");
            }
            ;
        }
        if (user.getPassword() != null && !"".equals(user.getPassword())) {
            if (!DataValidate.isValidPassword(user.getPassword())) {
                return Result.fail("密码格式错误");
            }
        }
        if (user.getIphoneNum() != null && !"".equals(user.getIphoneNum())) {
            if (!DataValidate.isValidIphoneNum(user.getIphoneNum())) {
                return Result.fail("手机号格式错误");
            }
        }
        if (user.getUserCategory() != null && !"".equals(user.getUserCategory())) {
            if (!DataValidate.isValidPattern(user.getUserCategory(), "^(?:[1-4](?:\\.\\d+)?|\\d)$")) {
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
        List<PrizeDto> result = prizeService.selectPrizeDtoByUser(prizeDto, user);
        UserSession.setAttribute("prize_" + prizeDto.getUserCategory(), result);
        return Result.success(result);
    }

    /**
     * 分页展示人员
     *
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回统一结果处理类(data : 返回分页对象 （ Pager ） ）)
     */
    @GetMapping("/select/pager")
    @RequirePermission({27L})
    public Result selectPager(@NotNull(message = "当前页码数不能为空") Integer page, @NotNull(message = "当前每页条数") Integer size) {
        return Result.success(userService.selectPager(page, size));
    }

    /**
     * 根据用户姓名和人员类别模糊查询
     *
     * @param userName     用户姓名
     * @param userCategory 用户类别
     * @return 返回统一结果处理类
     */
    @RequirePermission({27L})
    @GetMapping("/select/like")
    public Result selectLikeMatching(String userName, String userCategory) {
        //数据校验
        if (userCategory != null && !"".equals(userCategory)) {
            if (!DataValidate.isValidPattern(userCategory, "^(?:[1-4](?:\\.\\d+)?|\\d)$")) {
                return Result.fail("用户类别格式错误");
            }
        }

        return Result.success(userService.selectLikeMatching(userName, userCategory));
    }

    /**
     * 批量删除用户
     *
     * @param ids 用户id
     * @return 返回统一结果处理类
     */
    @RequirePermission({25L})
    @DeleteMapping("/delete")
    public Result deleteByIds(@NotEmpty(message = "用户id不能为空") @RequestParam long[] ids) {
        if (!userService.deleteByIds(ids)) {
            return Result.fail("删除用户失败");
        }
        return Result.success(null);
    }

    /**
     * 根据用户账号查询用户对应权限
     *
     * @param userAccount 用户账号
     * @return 返回统一结果处理类
     */
    @RequirePermission({40L,36L})
    @GetMapping("/select/userAuth")
    public Result selectAuthByUserAccount(@NotBlank(message = "用户账号不能为空") String userAccount) {
        return Result.success(userAuthService.selectAuthByUserAccount(userAccount));
    }

    /**
     * 修改用户对应权限
     *
     * @param userAccount 用户账号
     * @param ids 权限id数组
     * @return 返回统一结果处理类
     */
    @RequirePermission({39L})
    @GetMapping("/update/userAuth")
    public Result updateAuthByUserAccount(@NotBlank(message = "用户账号不能为空") String userAccount, @RequestParam long[] ids, HttpServletRequest request) {
        return Result.success(userAuthService.updateAuthByUserAccount(userAccount, ids, request.getHeader("Access-Token")));
    }
}
