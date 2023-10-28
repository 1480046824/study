package com.yq.shop.pojo;

/**
 * 用户学历类
 */

import lombok.Data;

@Data
public class UserEducation {
    /**
     * 用户学历id
     */
    private Long  educationId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户的学位信息
     */
    private String degree;
    /**
     * 用户的专业信息
     */
    private String major;
    /**
     * 毕业院校
     */
    private String university;
    /**
     * 毕业年份
     */
    private String graduationYear;
}
