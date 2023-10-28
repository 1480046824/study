package com.yq.shop.utils.valid;

import com.yq.shop.mapper.AreaCodeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.ArrayList;


/**
 * 实现 ConstraintValidator 接口，
 * 其中 ConstraintValidator 的泛型，一个需要指定自定义的注解，一个需要指定需要获取的值的类型。
 * 比如：
 * ConstraintValidator<TestValid, String> 中
 * TestValid   表示自定义注解
 * String      表示获取的值的类型
 * 即定义规则，判断一个 String 的值的长度是否满足条件
 */
@Component
public class IdentityCardValidConstraintValidtor implements ConstraintValidator<IdentityCardValid, String> {

    @Autowired
    private AreaCodeMapper areaCodeMapper;
    /**
     * 用于保存自定义的（默认）长度
     */
    private int length;

    /**
     * 初始化方法，获取默认数据
     *
     * @param constraintAnnotation 注解对象
     */
    @Override
    public void initialize(IdentityCardValid constraintAnnotation) {
        length = constraintAnnotation.length();

    }

    /**
     * 自定义校验规则，如果 String 为 Null 或者 长度大于 5，则校验失败（返回 false）
     *
     * @param value   需要校验的值
     * @param context
     * @return true 表示校验成功，false 表示校验失败
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return isValidIDCard(value);
    }

    /**
     * 检验身份证号
     */
    private boolean isValidIDCard(String idCard) {
        idCard = idCard.substring(0, 6);
        // 查询数据库获得所有地区号
        ArrayList<Long> lists = areaCodeMapper.selectAll();

        // 比对当前地区号是否存在
        for (Long list : lists) {
            if (idCard.equals(list.toString())) {
                return true;
            }
        }
        return false;
    }


}

