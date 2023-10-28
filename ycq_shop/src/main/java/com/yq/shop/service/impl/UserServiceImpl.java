package com.yq.shop.service.impl;

import com.yq.shop.mapper.AreaCodeMapper;
import com.yq.shop.mapper.UserEducationMapper;
import com.yq.shop.mapper.UserMapper;
import com.yq.shop.pojo.Pager;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.UserEducation;
import com.yq.shop.pojo.dto.UserDto;
import com.yq.shop.service.UserAuthService;
import com.yq.shop.service.UserService;
import com.yq.shop.utils.UserIdSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

@Service
//开启事务
@Transactional
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserEducationMapper userEducationMapper;
    @Autowired
    private AreaCodeMapper areaCodeMapper;
    @Autowired
    private UserAuthService userAuthService;

    /**
     * 用户注册
     * @param user 用户类
     * @return 返回提示信息
     * @throws Exception
     */
    @Override
    public String register(User user) throws Exception {
       /* if (userMapper.selectByAccount(user.getUserAccount()) != null) {
            return "用户已经注册";
        }
        // 校验数据
        if (user.getUserAccount() == null && user.getUserName() == null && user.getPassword() == null) {
            return "账号、姓名、密码不能为空";
        }*/

        // 完善用户信息
        user.setPassword(encryptPassword(user.getPassword()));
        /*
         * user.setDeviceNumber("vivo-iqoo-neo5");
         * user.setCreatedDate(LocalDateTime.now());
         */
        user.setIpAddr(getInternalIP());

        // System.out.println(userMapper.save(user));

        if (userMapper.save(user) > 0) {
            return "注册成功";
        }
        return "注册异常";

    }

    /**
     * 普通用户登录
     */
    @Override
    public String login(User user) {
        // 根账号获取user
        User newUser = userMapper.selectByAccount(user.getUserAccount());
        if (newUser == null || !encryptPassword(user.getPassword()).equals(newUser.getPassword())
                && !user.getIpAddr().equals(newUser.getIpAddr())) {
            return "密码不正确或ip非法";
        }

        // 将用户id保存到session和ThreadLocal
        UserIdSession.setAttribute(user.getUserAccount(), user.getUserCategory());
        return "登录成功";
    }

    /**
     * 用户信息认证1:姓名、身份证验证
     * @return
     */
    @Override
    public boolean infoAuthentication1(UserDto user) {
        // 完善数据
        User newUser = userMapper.selectByUserName(user.getUserName());
        if(newUser == null){
            log.debug("该用户名称不存在");
            return false;
        }
        newUser.setIdentityCard(user.getIdentityCard());

        // 保存信息
        userMapper.updateById(newUser);

        if (userMapper.updateById(newUser) <= 0) {
            log.debug("用户信息认证失败");
            return false;
        }
        log.debug("用户信息认证成功");
        return true;
    }

    /**
     * 用户信息验证认证2:姓名、学历
     */
    @Override
    public boolean infoAuthentication2(UserDto user) {
        /*System.out.println(user.toString());
        if (user.getUserName() == null && user.getUserId() == null && user.getDegree() == null
                && user.getUniversity() == null && user.getMajor() == null) {
            return "用户信息不完整";
        }

        // 完善数据
        user.setGraduationYear(LocalDate.now().toString());
*/
        // 保存信息
        UserEducation userEducation = new UserEducation();
        BeanUtils.copyProperties(user, userEducation);

        Integer integer = userEducationMapper.updateByUserId(userEducation);
        if (integer <= 0) {
            log.debug("用户信息认证失败");
            return false;
        }
        log.debug("用户信息认证成功");
        return true;

    }

    /**
     * 用户信息认证3:有无犯罪记录
     */
    @Override
    public boolean infoAuthentication3(UserDto user) {
        if (user.getUserName() == null && user.getCriminalRecord() == null && user.getUserAccount() == null) {
            log.debug("用户信息不完整");
            return false;
        }

        // 检测是否犯罪
        User newUser = userMapper.selectByUserName(user.getUserName());
        if(newUser.getCriminalRecord() == null || newUser.getCriminalRecord() == 0){
            log.debug("该用户名称不存或没有犯罪记录");
            return false;
        }
        return true;

    }

    /**
     * 用户信息认证4:姓名、身份证、银行卡验证
     * @return
     */
    @Override
    public boolean infoAuthentication4(UserDto user) {
        // 完善数据
        User newUser = userMapper.selectByAccount(user.getUserAccount());
        if(newUser == null){
            log.debug("修改用户名称不存在");
            return false;
        }
        newUser.setIdentityCard(user.getIdentityCard());
        newUser.setBankCardNumber(user.getBankCardNumber());
        // 保存信息
        int i = userMapper.updateById(newUser);

        if (i <= 0) {
            log.debug("用户信息认证失败");
            return false;
        }
        return true;

    }

    /**
     * 用户信息认证5:姓名、身份证、手机号验证
     * @return
     */
    @Override
    public boolean infoAuthentication5(UserDto user) {

        // 验证验证码
        if (!isValidPhoneAuthNumber(user.getIphoneNum().toString(), user.getCode())) {
            log.debug("验证码错误");
            return false;
        }
        // 完善数据
        User newUser = userMapper.selectByUserName(user.getUserName());
        if(newUser == null){
            log.debug("该用户名称不存在");
            return false;
        }
        newUser.setIdentityCard(user.getIdentityCard());
        newUser.setIphoneNum(user.getIphoneNum());

        // 保存信息
        int i = userMapper.updateById(newUser);

        if (i <= 0) {
            log.debug("用户信息认证失败");
            return false;
        }
        log.debug("用户信息认证成功");
        return true;

    }

    /**
     * 用户更新信息
     */
    @Override
    public boolean updateInfo(User user, Object code) {
        // 验证密码是否正确
        User newUser = userMapper.selectByAccount(user.getUserAccount());
        if (newUser == null || user.getPassword().equals(newUser.getPassword()) ) {
            log.debug("旧密码不正确或改账号不存在");
            return false;
        }
        // 验证手机验证码是否正确
        System.out.println(newUser.getIphoneNum().toString());
        Object phoneCode = UserIdSession.getAttribute(newUser.getIphoneNum().toString());
        if (phoneCode == null) {
            log.debug("请发送验证码");
            return false;
        }
        if (!phoneCode.equals(code)) {
            log.debug("验证码错误");
            return false;
        }

        //判断是否修改权限
        if(user.getUserCategory() != newUser.getUserCategory()){
            //修改权限
            boolean b = userAuthService.deleteAuth(newUser, null);
            if(!b){
                log.debug("删除权限异常");
                return false;
            }
            userAuthService.giveBaseAuth(user);
        }

        //完善信息
        user.setPassword(encryptPassword(user.getPassword()));

        if (userMapper.updateById(user) <= 0) {
            log.debug("用户更新信息异常");
            return false;
        }
        ;
        log.debug("用户成功更新信息");
        return true;
    }

    /**
     * MD5加密
     *
     * @param password
     * @return
     */
    private String encryptPassword(String password) {
        try {
            // 创建 MessageDigest 实例并指定使用 MD5 算法
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            // 将密码转换为字节数组
            byte[] passwordBytes = password.getBytes();
            // 对密码进行加密
            byte[] encryptedBytes = messageDigest.digest(passwordBytes);

            // 将加密后的字节数组转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : encryptedBytes) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 获取内网ip
     *
     * @return
     */
    private String getInternalIP() {
        String ip = "";
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = networkInterfaces.nextElement();
                Enumeration<InetAddress> addresses = networkInterface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress address = addresses.nextElement();
                    if (!address.isLoopbackAddress() && !address.isLinkLocalAddress() && address.isSiteLocalAddress()) {
                        ip = address.getHostAddress();
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return ip;
    }

    /**
     * 检验身份证号
     */
    private boolean isValidIDCard(String idCard) {
        // 查询数据库获得所有地区号
        ArrayList<Long> lists = areaCodeMapper.selectAll();

        // 比对当前地区号是否存在
        for (Long list : lists) {
            if (idCard.equals(list.toString())) {
                return true;
            }
            // System.out.println(list + " " + idCard.equals(list));
        }
        return false;
    }

    /**
     * 验证银行卡号
     */
    private boolean isValidBankCardNumber(String bankCardNumber) {
        // 去除银行卡号中的空格和非数字字符
        String cleanBankCardNumber = bankCardNumber.replaceAll("\\s+", "").replaceAll("\\D", "");
        if (cleanBankCardNumber.length() < 12 || cleanBankCardNumber.length() > 19) {
            return false; // 银行卡号长度不符合要求
        }

        // 逆序处理银行卡号各位数字
        StringBuilder reversedNumber = new StringBuilder(cleanBankCardNumber).reverse();

        int sum = 0;
        for (int i = 0; i < reversedNumber.length(); i++) {
            int digit = Character.digit(reversedNumber.charAt(i), 10);
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
        }

        return sum % 10 == 0;
    }

    /**
     * 检验手机号
     */
    private boolean isValidPhoneNumber(String phoneNumber) {
        // 手机号正则表达式，根据需要可以进行修改
        String regex = "^1[3456789]\\d{9}$";
        // 判断手机号是否匹配正则表达式
        return phoneNumber.matches(regex);
    }

    /**
     * 检验手机验证码
     */
    private boolean isValidPhoneAuthNumber(String iphoneNum, String code) {
        // 获取验证码
        String codeVaild = (String) UserIdSession.getAttribute(iphoneNum);
        if (code == null || codeVaild == null) {
            return false;
        }
        return codeVaild.equals(code);
    }

    /**
     * 查询用户
     */
    @Override
    public User selectUser(UserDto user) {
        // 校验数据
        if (user.getUserAccount() == null) {
            return null;
        }
        // 查询用户
        User u = userMapper.selectByAccount(user.getUserAccount());
        return u;
    }

    /**
     * 分页查询
     * @param page 当前页码数
     * @param size 每页大小
     * @return 返回分页对象
     */
    @Override
    public Pager findByUserPager(Integer page, Integer size) {
        //构建查询参数
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("page", (page - 1) * size);
        params.put("size", size);

        List<User> list = userMapper.findUserByPage(params);

        //构建分页参数
        Pager<User> pager = new Pager<User>();
        pager.setPage(page);
        pager.setSize(list.size());
        pager.setData(list);
        pager.setTotal(userMapper.findUserCount());
        return pager;
    }

}
