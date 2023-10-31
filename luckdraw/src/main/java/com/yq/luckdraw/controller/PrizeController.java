package com.yq.luckdraw.controller;

import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;


/**
 * @Classname PrizeController
 * @Description 奖品controller
 * @Date 2023/10/27 16:50
 * @Created by Administrator
 */
@RestController
@RequestMapping("/prize")
@Api(value = "奖品接口类", tags = "抽奖")
@Validated
public class PrizeController {
    @Autowired
    private PrizeService prizeService;

    /**
     * 分页展示奖品

     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回统一结果处理类(data : 返回分页对象 （ Pager ） ）)
     */
    @GetMapping("/select/pager")
    public Result selectPager(@NotNull(message = "当前页码数不能为空") Integer page, @NotNull(message = "当前每页条数") Integer size) {
        return Result.success(prizeService.selectPager(page, size));
    }

    /**
     * 奖品信息修改
     *
     * @param prizeDto 奖品dto对象
     * @return 返回统一结果处理类
     */
    @PutMapping("/update")
    public Result updatePrize(@Validated(UpdateGroup.class) @RequestBody PrizeDto prizeDto) {
        if(!prizeService.updatePrize(prizeDto)){
            return Result.fail("奖品修改失败");
        }
        return Result.success(null);
    }

    /**
     * 添加奖品
     *
     * @param prizeDto 奖品dto对象
     * @return 返回统一结果处理类
     */
    @PostMapping("/add")
    public Result addPrize(@Validated(AddGroup.class) @RequestBody PrizeDto prizeDto) {
        if(!prizeService.addPrize(prizeDto)){
            return Result.fail("添加奖品失败");
        }
        return Result.success(null);
    }

    /**
     * 删除奖品
     *
     * @param ids 根据奖品id删除
     * @return 返回返回统一结果处理类
     */
    @DeleteMapping("/delete")
    public Result deletePrize(@NotEmpty(message = "奖品id不能为空") long[] ids) {
        if(!prizeService.deletePrize(ids)){
            return Result.fail("删除奖品失败");
        }
        return Result.success(null);
    }

    /**
     * 根据奖品名称、奖品类型、人员类别模糊匹配
     * @param prizeDto 奖品dto类
     * @return 返回统一结果处理类
     */
    @PostMapping("/select/like")
    public Result selectLikeMatching(@RequestBody PrizeDto prizeDto){
        return Result.success(prizeService.selectLikeMatching(prizeDto));
    }
}
