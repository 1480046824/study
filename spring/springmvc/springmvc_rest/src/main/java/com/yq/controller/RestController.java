package com.yq.controller;

import com.yq.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

/**
 * rest快速入门
 */
@Controller
public class
RestController {
    @RequestMapping(value="/rests/{id}",method= RequestMethod.POST)
    @ResponseBody
    public User add(@PathVariable int id){
        System.out.println("add..."+id);
        User user = new User();
        user.setName("lihua");
        user.setId(19);
        user.setPassword("124522");
        return user;
    }
   @RequestMapping(value="/rests/{id}",method=RequestMethod.DELETE)
    @ResponseBody
    public String delete(@PathVariable int id){
       System.out.println("delete..."+id);
        return "delete ...";
    }
    @RequestMapping(value="/rests",method=RequestMethod.PUT)
    @ResponseBody
    public String modify(){
        System.out.println("modify....");
        return "modify...";
    }
     @RequestMapping(value="/rests",method=RequestMethod.GET)
    @ResponseBody
    public List<User> selectAll(){
         System.out.println("selectAll...");
         List<User> list = new ArrayList<User>();
         User user = new User();
         user.setName("lihua");
         user.setId(19);
         user.setPassword("124522");
         User user1 = new User();
         user.setName("lihua");
         user.setId(19);
         user.setPassword("124522");
         User user2 = new User();
         user.setName("lihua");
         user.setId(19);
         user.setPassword("124522");
         list.add(user);
         list.add(user1);
         list.add(user2);
         return list ;
    }
}
