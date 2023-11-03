package com.yq.luckdraw.pojo.pool.processor;

import com.yq.luckdraw.pojo.dto.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @Classname RedPackageSendPrizeProcessor
 * @Description 红包发放奖品类
 * @Date 2023/11/1 17:53
 * @Created by Administrator
 */
@Component("RedPackageSendPrizeProcessor")
@Slf4j
public class RedPackageSendPrizeProcessor implements SendPrizeProcessor{
    @Override
    public void send(UserDto userDto) throws InterruptedException {
        synchronized (userDto){
            Thread.currentThread().wait(10000);
        }
        log.info("红包发放成功");
    }
}
