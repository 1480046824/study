package com.yq.orderservice.controller;

import com.yq.fegin.commons.UserService;
import com.yq.orderservice.pojo.Order;
import com.yq.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
//nacos自动刷新
@RefreshScope
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private RestTemplate restTemplate;
    @Value("${nacosconfig.data}")
    private String time;
    @Autowired
    private UserService userService;

   /*
   @GetMapping("/{id}")
    public String selectByUserId(@PathVariable Long id){
        Order order = orderService.getById(id);
        Long userId = order.getUserId();
        //远端调用
        String url = "http://user-service/users/"+userId;
        String user = restTemplate.getForObject(url, String.class);

        System.out.println(time);
        return order.toString()+user;
    }*/

    /**
     * 根据id查询order、user
     * feign的远程调用
     * @param id
     * @return
     */
   @GetMapping("/{id}")
   public String selectByUserId(@PathVariable Long id,@RequestHeader(value = "colors") String color2){
       Order order = orderService.getById(id);
       Long userId = order.getUserId();
       //远端调用
       String user = userService.getUser(userId);

       System.out.println(time+"======="+color2);
       return order.toString()+user;
   }
}
