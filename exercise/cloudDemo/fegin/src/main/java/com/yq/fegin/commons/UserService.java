package com.yq.fegin.commons;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="user-service")
public interface UserService {
    @GetMapping("/users/{id}")
    String getUser(@PathVariable Long id);
}
