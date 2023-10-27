package com.yq.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;

import java.time.LocalDateTime;

/**
 * 资讯
 */
public class Informations {
    private Long id;
    private String title;
    private String content;
    private Integer  replyCount;
    private Integer viewCount;
    @TableField(fill= FieldFill.INSERT)
    private LocalDateTime reportTime;
    @TableField(fill=FieldFill.INSERT_UPDATE)
    private LocalDateTime lastPostTime;

    @TableField(exist = false)
    private String context;
}
