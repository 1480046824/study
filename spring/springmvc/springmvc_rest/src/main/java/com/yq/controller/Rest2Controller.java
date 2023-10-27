package com.yq.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

/**
 * rest简化开发
 */
@RestController
@RequestMapping("/rest2")
public class Rest2Controller {
    @PostMapping("/{id}")
    public String add(@PathVariable String id){
        System.out.println("add..."+id);
        return "add....";
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id){
        System.out.println("delete..."+id);
        return "delete...";
    }
    @PutMapping
    public String modify(){
        System.out.println("modify...");
        return "modify...";
    }
    @GetMapping
    public String selectAll(){
        System.out.println("selectAll...");
        return "selectAll...";
    }
}
