package com.yq.luckdraw.controller;

import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.valid.DataValidate;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;


/**
 * @Classname PrizeController
 * @Description 奖品controller
 * @Date 2023/10/27 16:50
 * @Created by Administrator
 */
@RestController
@RequestMapping("/prize")
@Validated
public class PrizeController {
    @Autowired
    private PrizeService prizeService;
/*    @Autowired
    private RedisTemplate<String,Object> redisTemplate;*/

    /**
     * 分页展示奖品
     *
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
        //数据校验
        if(!DataValidate.isValidLong(prizeDto.getPrizeId())){
            return Result.fail("奖品id不正确");
        }
        if (prizeDto.getPrizeType() != null) {
            if (!DataValidate.isValidPattern(prizeDto.getPrizeType().toString(), "[0-5]") || !DataValidate.isValidInt(prizeDto.getPrizeType())) {
                return Result.fail("奖品类型不正确");
            }
        }
        if (prizeDto.getCreateTime() != null) {
            if (!DataValidate.isValidLocalDateTime(prizeDto.getCreateTime())) {
                return Result.fail("时间不能超过当前时间");
            }
        }
        if (prizeDto.getUpdateTime() != null) {
            if (!DataValidate.isValidLocalDateTime(prizeDto.getUpdateTime())) {
                return Result.fail("时间不能超过当前时间");
            }
        }
        if (prizeDto.getProbabilityId() != null) {
            if (!DataValidate.isValidLong(prizeDto.getProbabilityId())) {
                return Result.fail("奖品概率id不正确");
            }
        }

        //奖品修改
        if (!prizeService.updatePrize(prizeDto)) {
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
    @GetMapping("/add")
    public Result addPrize(@NotBlank(message = "奖品名称不能为空") String prizeName, String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position,
                           @NotNull(message = "奖品期数不能为空") Integer prizePhase, LocalDateTime createTime, LocalDateTime updateTime,
                           Long probabilityId, String userCategory, @NotNull(message = "奖品概率不能为空") Float probability, Integer prizeDayMaxTimes, Integer userPrizeMonthMaxTimes) {
        //数据校验
        if (prizeType != null) {
            if (!DataValidate.isValidPattern(prizeType.toString(), "[0-5]") || !DataValidate.isValidInt(prizeType)) {
                return Result.fail("奖品类型不正确");
            }
        }
        if (createTime != null) {
            if (!DataValidate.isValidLocalDateTime(createTime)) {
                return Result.fail("时间不能超过当前时间");
            }
        }
        if (updateTime != null) {
            if (!DataValidate.isValidLocalDateTime(updateTime)) {
                return Result.fail("时间不能超过当前时间");
            }
        }
        if (probabilityId != null) {
            if (!DataValidate.isValidLong(probabilityId)) {
                return Result.fail("奖品概率id不正确");
            }
        }
        if (userCategory != null && !userCategory.trim().equals("")) {
            if (!DataValidate.isValidPattern(userCategory, "^[1-3]$")) {
                return Result.fail("用户类别错误");
            }
        }

        //添加奖品
        PrizeDto prizeDto = new PrizeDto(prizeName, prizeUrl, prizeType, prizeStatus, position, prizePhase, createTime, updateTime, probabilityId,
                userCategory, probability, prizeDayMaxTimes, userPrizeMonthMaxTimes);
        if (!prizeService.addPrize(prizeDto)) {
            return Result.fail("添加奖品失败");
        }
        return Result.success(null);
    }
//
//    /**
//     * 添加奖品
//     *
//     * @param prizeDto 奖品dto对象
//     * @return 返回统一结果处理类
//     * */
//    @PostMapping("/add")
//    public Result addPrize(@Validated(AddGroup.class) @RequestBody PrizeDto prizeDto) {
//        if(!prizeService.addPrize(prizeDto)){
//            return Result.fail("添加奖品失败");
//        }
//        return Result.success(null);
//    }

    /**
     * 删除奖品
     *
     * @param ids 根据奖品id删除
     * @return 返回返回统一结果处理类
     */
    @DeleteMapping("/delete")
    public Result deletePrize(@NotEmpty(message = "奖品id不能为空") long[] ids) {
        if (!prizeService.deletePrize(ids)) {
            return Result.fail("删除奖品失败");
        }
        return Result.success(null);
    }

    /**
     * 根据奖品名称、奖品类型、人员类别模糊匹配
     *
     * @param prizeDto 奖品dto类
     * @return 返回统一结果处理类
     */
    @PostMapping("/select/like")
    public Result selectLikeMatching(@RequestBody PrizeDto prizeDto) {
        //数据校验
        if (prizeDto.getUserCategory() != null) {
            if (prizeDto.getUserCategory().trim().equals("") || !DataValidate.isValidPattern(prizeDto.getUserCategory(), "^[1-3]$")) {
                return Result.fail("人员类别不能为空或人员类别异常");
            }
        }
        if (prizeDto.getPrizeName() != null) {
            if (prizeDto.getPrizeName().trim().equals("")) {
                return Result.fail("奖品名称不能为空");
            }
        }
        if (prizeDto.getPrizeType() != null) {
            if (!DataValidate.isValidPattern(prizeDto.getPrizeType().toString(), "[0-5]") || !DataValidate.isValidInt(prizeDto.getPrizeType())) {
                return Result.fail("奖品类型异常");
            }
        }
        return Result.success(prizeService.selectLikeMatching(prizeDto));
    }
}
