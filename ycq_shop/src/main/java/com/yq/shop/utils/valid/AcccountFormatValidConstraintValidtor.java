package com.yq.shop.utils.valid;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * 实现 ConstraintValidator 接口，
 * 其中 ConstraintValidator 的泛型，一个需要指定自定义的注解，一个需要指定需要获取的值的类型。
 * 比如：
 *  ConstraintValidator<TestValid, String> 中
 *      TestValid   表示自定义注解
 *      String      表示获取的值的类型
 * 即定义规则，判断一个 String 的值的长度是否满足条件
 */
public class AcccountFormatValidConstraintValidtor implements ConstraintValidator<AccountFormatValid, String> {

    /**
     * 用于保存自定义的（默认）长度
     */
    private int length;

    /**
     * 初始化方法，获取默认数据
     * @param constraintAnnotation 注解对象
     */
    @Override
    public void initialize(AccountFormatValid constraintAnnotation) {
        length = constraintAnnotation.length();
    }

    /**
     * 自定义校验规则，如果 String 为 Null 或者 长度大于 5，则校验失败（返回 false）
     * @param value 需要校验的值
     * @param context
     * @return true 表示校验成功，false 表示校验失败
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return isValidAccount(value);
    }



    /**
     * 账号校验
     * @param account 用户账号
     * @return 如果返回 true，表示账号格式正确；如果返回 false，则表示账号格式不符合要求
     */
    private static boolean isValidAccount(String account) {
        // 定义账号格式的正则表达式
        String regex = "^[a-zA-Z0-9_-]{4,16}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(account);

        return matcher.matches();
    }


}