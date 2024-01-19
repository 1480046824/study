package com.xc.content.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @CLassName :   CourseMarket
 * @description :
 * @Date :  2023/12/7 10:48
 * @Created BxSmecta
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseMarket implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 主键，课程id
     */
    private Long id;

    /**
     * 收费规则，对应数据字典
     */
    private String charge;

    /**
     * 现价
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

    public CourseMarket(Long id) {
        this.id = id;
    }
}
