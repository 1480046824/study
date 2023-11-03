package com.yq.luckdraw.pojo.pool.processor;

import com.yq.luckdraw.pojo.dto.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @Classname RedPackageSendPrizeProcessor
 * @Description 优惠券发放奖品类
 * @Date 2023/11/1 17:53
 * @Created by Administrator
 */
@Component("FreebieSendPrizeProcessor")
@Slf4j
public class FreebieSendPrizeProcessor implements SendPrizeProcessor{
    @Override
    public void send(UserDto userDto) throws InterruptedException {
        synchronized (userDto){
            Thread.currentThread().wait(10000);
        }
        log.info("优惠券发放成功");
    }
}
