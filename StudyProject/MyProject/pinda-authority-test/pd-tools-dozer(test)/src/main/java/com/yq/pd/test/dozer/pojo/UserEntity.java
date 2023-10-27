package com.yq.pd.test.dozer.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class UserEntity {
    private String userId;
    private String userName;
    private int userAge;
    private String address;
    private Date birthday;
}
