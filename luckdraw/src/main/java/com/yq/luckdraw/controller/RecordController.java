package com.yq.luckdraw.controller;

import com.yq.luckdraw.commons.RequirePermission;
import com.yq.luckdraw.service.RecordService;
import com.yq.luckdraw.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 * @Classname RecordController
 * @Description 奖品记录controller
 * @Date 2023/11/20 16:02
 * @Created by Administrator
 */
@RestController
@RequestMapping("/record")
@Validated
public class RecordController {

    @Autowired
    private RecordService recordService;

    /**
     * 分页展示奖品记录
     * @param page 当前页码数11
     * @param size 当前每页条数
     * @return 返回统一结果处理类
     */
    @RequirePermission({32L,31L})
    @GetMapping("/select/pager")
    public Result selectPager(@NotNull(message = "当前页码数不能为空") Integer page, @NotNull(message = "当前每页条数不能为空") Integer size){
        return Result.success(recordService.selectPager(page,size));
    }


    /**
     * 根据用户账号和中奖日期模糊查询
     * @param userAccount 用户账号
     * @param date 中将日期
     * @return 返回统一结果处理类
     */
    @RequirePermission({32L})
    @GetMapping("/select/like")
    public Result selectLikeMatching(String userAccount, @DateTimeFormat(pattern = "yyyy-MM-dd")Date date,@RequestParam(value = "page",required = false) Integer page,@RequestParam(value = "size",required = false)Integer size){
        //数据处理
        LocalDate daily = null;
        if(date != null){
            ZoneId zoneId = ZoneId.systemDefault();
            daily = date.toInstant().atZone(zoneId).toLocalDate();
        }
        if(page == null || page == 0 || size == null || size == 0){
            page = 1;
            size = 10;
        }
//        //数据处理
//        LocalDateTime daily1 = null;
//        if(daily != null && !"".equals(daily)) {
//            DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//            daily1 = LocalDateTime.parse(daily, dtf2);
//        }
        return Result.success(recordService.selectLikeMatching(userAccount,daily,page,size));
    }

    /**
     *  批量删除中奖记录
     * @param ids 中奖记录id
     * @return 返回统一结果处理类
     */
    @DeleteMapping("/delete")
    public Result deleteByIds(@NotEmpty(message = "用户ids不能为空") @RequestParam long[] ids){
        if(!recordService.deleteByIds(ids)){
             return Result.fail("奖品中奖记录删除失败");
        }
        return Result.success(null);
    }
}
