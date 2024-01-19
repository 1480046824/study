package com.xc.content.pojo.dto;

import lombok.Data;

/**
 * @CLassName :   CourseBaseInfoDto
 * @description :
 * @Date :  2023/12/5 17:00
 * @Created BxSmecta
 */
@Data
public class CourseBaseInfoDto {
    /**
     * 收费规则，对应数据字典
     */
    private String charge;

    /**
     * 价格
     */
    private Float price;


    /**
     * 原价
     */
    private Float originalPrice;

    /**
     * 咨询qq
     */
    private String qq;

    /**
     * 微信
     */
    private String wechat;

    /**
     * 电话
     */
    private String phone;

    /**
     * 有效期天数
     */
    private Integer validDays;

    /**
     * 大分类名称
     */
    private String mtName;

    /**
     * 小分类名称
     */
    private String stName;
}
