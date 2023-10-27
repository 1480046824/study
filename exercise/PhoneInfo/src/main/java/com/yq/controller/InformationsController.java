package com.yq.controller;

import com.yq.pojo.Informations;
import com.yq.pojo.Replies;
import com.yq.service.InformationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/informations")
public class InformationsController {
    @Autowired
    private InformationsService informationsService;
    /**
     *A.查询所有资讯并按最后回复时间降序
     * @return
     */
    @GetMapping
    public Informations selectIns(){
        return informationsService.selectIns();
    }

    /**
     * 根据资讯 id 查询指定资讯的详细信息及其全部回复信息
     */
    @GetMapping("/{id}")
    public Informations selectInsandRepliesInfo(@PathVariable Long id){
        return informationsService.selectInsandRepliesInfo(id);
    }

    /**
     * C.修改指定资讯的查看次数
     */
    @PutMapping("/{count}")
    public  void modifyViewCount(@PathVariable Integer count){
       informationsService.modifyViewCount(count);
    }

    /**
     * D.保存回复信息
     */
    @PostMapping
    public void insertContent(@RequestBody Replies replies){
        informationsService.insertContent(replies);
    }

    /**
     * 修改指定资讯的回复次数及最后回复时间
     */
    @PutMapping
    void modifyReplyCountAndLastPostTime(@RequestBody Informations informations){
        informationsService.modifyReplyCountAndLastPostTime(informations);
    }
}
