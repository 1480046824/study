package com.yq.shop.controller;

import com.yq.shop.common.RequirePermission;
import com.yq.shop.pojo.Logs;
import com.yq.shop.pojo.Pager;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.UserAuth;
import com.yq.shop.pojo.dto.UserDto;
import com.yq.shop.service.UserAuthService;
import com.yq.shop.service.UserService;
import com.yq.shop.utils.AutoLogout;
import com.yq.shop.utils.Result;
import com.yq.shop.utils.UserIdSession;
import com.yq.shop.utils.logs.LogsLevel;
import com.yq.shop.utils.logs.LogsRecord;
import com.yq.shop.utils.sms.ValidateCodeUtils;
import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    // 日志对象
    private final static Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;
    @Autowired
    private LogsRecord logsRecord;
    @Autowired
    private UserAuthService userAuthService;

    UserController() {

    }

    /**
     * 分页查询
     */
    @GetMapping("/page")
    @RequirePermission(3L)
    public Result<Pager> selectByUserPager( @RequestParam("page") Integer page, @RequestParam("size") Integer size) {
        Pager pager = userService.findByUserPager(page, size);

        return Result.success(pager);
    }

    /**
     * 用户注册
     *
     * @throws Exception
     */
    @PostMapping("/register")
    public String register(@Validated(AddGroup.class) @RequestBody User user) throws Exception {

        // 赋予员工对应身份信息
        userAuthService.giveBaseAuth(user);

        return userService.register(user);
    }

    /**
     * 普通用户登录
     */
    /**
     *
     * @param user
     * @return
     */
    @GetMapping("/login")
    public Result<String> login(@Validated(SelectGroup.class) @RequestBody User user) {
        // 记录日志
        String msg = user.getUserAccount() + "普通用户登录";
        logger.debug(msg);
        logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), LogsLevel.LOG_LEVEL_LOGIN, msg));

        String result = userService.login(user);
        AutoLogout.autoLogout(user);
        return new Result<>(10000, "", result);
    }

    /**
     * 用户信息认证1:姓名、身份证验证
     *
     * @throws IOException
     */
    @PostMapping("/auth/userInfo1")
    @RequirePermission(2L)
    public Result<String> infoValid1(@Validated(UpdateGroup.infoValid1.class) @RequestBody UserDto userDto) throws IOException {


        boolean result = userService.infoAuthentication1(userDto);
        if (result) {
            return new Result<>(10000, "success", "用户信息认证成功");
        }
        return new Result<>(10001, "fail", "用户信息认证失败");
    }

    /**
     * 用户信息认证2:姓名、学历验证
     */
    @PostMapping("/auth/userInfo2")
    @RequirePermission(2L)
    public Result<String> infoValid2(@Validated(UpdateGroup.infoValid2.class) @RequestBody UserDto userDto, HttpServletResponse response) {


        boolean result = userService.infoAuthentication2(userDto);
        if (result) {
            return new Result<>(10000, "success", "用户信息认证成功");
        }
        return new Result<>(10001, "fail","用户信息认证失败");
    }

    /**
     * 用户信息认证3:有无犯罪记录
     */
    @PostMapping("/auth/userInfo3")
    @RequirePermission(2L)
    public Result<String> infoValid3(@Validated(UpdateGroup.infoValid3.class) @RequestBody UserDto userDto) {
        if( userService.infoAuthentication3(userDto)){
            return new Result<>(10000, "success","用户认证成功，用户没有犯罪记录");
        }
        return new Result<>(10000, "success","用户认证成功，用户有犯罪记录");
    }

    /**
     * 用户信息认证4:姓名、身份证、银行卡验证
     */
    @PostMapping("/auth/userInfo4")
    @RequirePermission(2L)
    public Result<String> infoValid4(@Validated(UpdateGroup.infoValid4.class) @RequestBody UserDto userDto) {
        boolean result = userService.infoAuthentication4(userDto);
        if (!result) {
            return new Result<>(10000, "success", "用户信息认证失败");
        }
        return new Result<>(10001, "fail", "用户信息认证成功");
    }

    /**
     * 用户信息认证5:姓名、身份证、手机号验证
     */
    @PostMapping("/auth/userInfo5")
    @RequirePermission(2L)
    public Result<String> infoValid5(@Validated(UpdateGroup.infoValid5.class) @RequestBody UserDto userDto) {
        boolean result = userService.infoAuthentication5(userDto);
        if (result) {
            return new Result<>(10000, "success", "用户信息认证成功");
        }
        return new Result<>(10001, "fail", "用户信息认证失败");
    }

    /**
     * 用户更新信息
     */
    @PutMapping("/update")
    @RequirePermission({2L,12L,15L})
    public Result<String> updateInfo(@Validated(UpdateGroup.class) @RequestBody UserDto user) {
        boolean result = userService.updateInfo(user, user.getCode());
        if (result) {
            return new Result<>(10000, "success", "用户更新信息成功");
        }
        return new Result<>(10001, "fail", "用户更新信息失败");
    }

    /**
     * 用户查询
     */
    @GetMapping("/select")
    @RequirePermission(3L)
    public Result<User> selectUser(@Validated(SelectGroup.class) @RequestBody UserDto user) {

        // 用户查询
        User result = userService.selectUser(user);
        if (result == null) {
            Result.fail(result);
        }
        return Result.success(result);
    }

    /**
     * 用户退出
     */
    @GetMapping("/logout")
    public Result<String> logout(String account,HttpServletRequest request) {
        // 记录日志
        String msg = account + "用户退出:";
        logger.debug(msg);
        logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), LogsLevel.LOG_LEVEL_OPERATION, msg));

        UserIdSession.removeAttribute(request.getHeader("Access-Token"));
        return Result.success("用户退出");
    }

    /**
     * 发送短信验证码
     *
     * @param user
     * @param
     */
    @PostMapping("/sendMsg")
    public String sendMsg(@RequestBody User user) {
        // 生成验证码
        String code = ValidateCodeUtils.generateValidateCode(4).toString();
        System.out.print(code);
        // 记录用户操作
        AutoLogout.userPerformedOperation(user.getUserAccount());

        // 记录日志
        String msg = user.getUserAccount() + "用户发送验证码: " + code;
        logger.debug(msg);
        logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), LogsLevel.LOG_LEVEL_OPERATION, msg));

        // 发送短信
        /* SMSUtils.sendMessage("","",user.getPhone(),code); */

        // 将短信验证码存到session中()
        UserIdSession.setAttribute(user.getIphoneNum().toString(), code);
//        //将短信验证码存到redis中
//       redisTemplate.opsForValue().set("login_"+user.getPhone(),code,60, TimeUnit.SECONDS);
        return code;
    }

    /**
     * 赋予员工权限
     */
    @GetMapping("/give/auth")
    public Result<String> giveAuth(@RequestBody List<UserAuth> userAuths) {
        UserAuth currentUserAuth = userAuths.get(0);

        // 记录用户操作
        AutoLogout.userPerformedOperation(currentUserAuth.getUserAccount());

        // 记录日志
        String msg = currentUserAuth.getUserAccount() + "赋予员工权限";
        logger.debug(msg);
        logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), LogsLevel.LOG_LEVEL_OPERATION, msg));

        String result = userAuthService.giveAuth(currentUserAuth, userAuths.subList(1, userAuths.size()));
        if ("赋予权限成功".equals(result)) {
            return Result.success(result);
        }
        return Result.fail(result);
    }
}
