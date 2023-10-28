package com.yq.shop.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.yq.shop.utils.valid.group.SelectGroup;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * 日志对象
 */
@Data
public class Logs {
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 记录日志的时间
     */
    private String timestamp;
    /**
     * 日志类别
     */
    @NotEmpty(message = "日志级别不能为空",groups = SelectGroup.ValidateSequence.Validate1.class)
    private String logLevel;
    /**
     * 实际的日志消息文本。
     */
    private String message;
    /**
     * 用户账号
     */
    @TableField(exist = false)
    private String userAccount;

	public Logs(Integer id, String timestamp, String logLevel, String message) {
		this.id = id;
		this.timestamp = timestamp;
		this.logLevel = logLevel;
		this.message = message;
	}
}
