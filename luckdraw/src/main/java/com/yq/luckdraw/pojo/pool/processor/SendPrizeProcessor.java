package com.yq.luckdraw.pojo.pool.processor;

import com.yq.luckdraw.pojo.dto.UserDto;

/**
 * @Classname SendPrizeProcessor
 * @Description 奖品发放处理器
 * @Date 2023/11/1 17:27
 * @Created by Administrator
 */
public interface SendPrizeProcessor {

    /**
     * 发放奖品
     * @param userDto 用户dto对象
     */
    void send(UserDto userDto) throws InterruptedException;
}
