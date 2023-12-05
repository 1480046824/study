package com.yq.luckdraw.controller;

import com.yq.luckdraw.commons.RequirePermission;
import com.yq.luckdraw.mapper.PrizeMapper;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.UserSession;
import com.yq.luckdraw.utils.valid.DataValidate;
import com.yq.luckdraw.utils.valid.ValidList;
import com.yq.luckdraw.utils.valid.group.DeleteGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;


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
    @Autowired
    private MediaFilesController mediaFilesController;
    @Autowired
    private PrizeMapper prizeMapper;
    @Autowired
    private UserService userService;

    /**
     * 分页展示奖
     *
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回统一结果处理类(data : 返回分页对象 （ Pager ） ）)
     */
    @RequirePermission({31L})
    @GetMapping("/select/pager")
    public Result selectPager(@NotNull(message = "当前页码数不能为空") Integer page, @NotNull(message = "当前每页条数不能为空") Integer size) {
        return Result.success(prizeService.selectPager(page, size));
    }

    /**
     * 奖品信息修改
     *
     * @return 返回统一结果处理类
     */
    @RequirePermission({30L})
    @PostMapping("/update")
    public Result updatePrize(@Validated(UpdateGroup.class) @RequestBody PrizeDto prizeDto,HttpServletRequest request) {
        //数据校验
        if(prizeDto.getPrizePhase() != null || prizeDto.getPrizeDayMaxTimes() != null){
            return Result.fail("非法传入奖品剩余期数或非法传入奖品抽中期数");
        }
        if (!DataValidate.isValidLong(prizeDto.getPrizeId())) {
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
        //删除用户对应奖品缓存
        UserSession.removeAttribute("prize_1");
        UserSession.removeAttribute("prize_2");
        UserSession.removeAttribute("prize_3");
        return Result.success(null);
    }


    /**
     * 添加奖品
     * @return 返回统一结果处理类
     */
    @RequirePermission({28L})
    @PostMapping("/add")
    public Result addPrize(@NotBlank(message = "奖品名称不能为空") String prizeName, String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position,
                           @NotNull(message = "奖品总期数不能为空") Integer prizePhaseAll, LocalDateTime createTime, LocalDateTime updateTime,
                           Long probabilityId, String userCategory, @NotNull(message = "奖品概率不能为空") Float probability, Integer prizeDayMaxTimes, Integer userPrizeMonthMaxTimes,
                           @RequestPart(value = "image", required = false) MultipartFile image, HttpServletRequest request) {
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


        //上传图片
        User user = new User();
        if (image != null && image.getSize() != 0) {
            user.setUserImage(UUID.randomUUID() + ".jpg");
            mediaFilesController.saveOrUpdateImageFile(user, image);
        }
        //添加奖品
        PrizeDto prizeDto = new PrizeDto(prizeName, user.getUserImage(), prizeType, prizeStatus, position, prizePhaseAll, createTime, updateTime, probabilityId,
                userCategory, probability, prizeDayMaxTimes, userPrizeMonthMaxTimes);
        if (!prizeService.addPrize(prizeDto)) {
            return Result.fail("添加奖品失败");
        }
        //删除用户对应奖品缓存
        if(userCategory != null){
            UserSession.removeAttribute("prize_"+userCategory);
        }else{
            UserSession.removeAttribute("prize_3");
        }
        return Result.success(null);
    }

//    /**
//     * 添加奖品
//     *
//     * @param prizeDto 奖品dto对象
//     * @return 返回统一结果处理类
//     * */
//    @PostMapping("/add")
//    public Result addPrize(@Validated(AddGroup.class) @RequestBody PrizeDto prizeDto,@RequestPart(value = "image",required = false) MultipartFile image, HttpServletRequest request) {
////        if(image.getSize() != 0) {
////            //上传图片
////            User user = new User();
////            String imageName = image.getOriginalFilename();
////            String preName = imageName.substring(imageName.indexOf("."));
////            System.out.println(imageName.substring(imageName.indexOf(".")));
////            user.setUserImage(UUID.randomUUID() + preName);
////            try {
////                mediaFilesController.saveOrUpdateImageFile(user, image, request);
////            } catch (Exception e) {
////                e.printStackTrace();
////                throw new SystemException("图片上传失败");
////            }
////            prizeDto.setPrizeUrl(user.getUserImage());
////        }
//        if(!prizeService.addPrize(prizeDto)){
//            return Result.fail("添加奖品失败");
//        }
//        return Result.success(null);
//    }

//    /**
//     * 删除奖品
//     *
//     * @param ids 根据奖品id删除
//     * @return 返回返回统一结果处理类
//     */
//    @DeleteMapping("/delete")
//    public Result deletePrize(@NotEmpty(message = "奖品id不能为空") @RequestParam long[] ids) {
//       /* long[] ids1 = new long[ids.length];
//        for(int i = 0;i< ids.length;i++){
//            Long l = Long.valueOf(ids[i]);
//            long[] longs = {l};
//            System.arraycopy(longs,0,ids1,i,longs.length);
//        }*/
//        if (!prizeService.deletePrize(ids)) {
//            return Result.fail("删除奖品失败");
//        }
//        return Result.success(null);
//    }

    /**
     * 删除奖品
     *
     * @param prizeDtoList 根据奖品Dto删除
     * @return 返回返回统一结果处理类
     */
    @RequirePermission({29L})
    @PostMapping("/delete")
    public Result deletePrize(@Validated(DeleteGroup.class) @RequestBody ValidList<PrizeDto> prizeDtoList) {
        if (!prizeService.deletePrize(prizeDtoList)) {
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
    @RequirePermission({31L})
    public Result selectLikeMatching(@RequestBody PrizeDto prizeDto) {
        //数据校验
        if (prizeDto.getUserCategory() != null && !prizeDto.getUserCategory().trim().equals("") ) {
            if (!DataValidate.isValidPattern(prizeDto.getUserCategory(), "^[1-3]$")) {
                return Result.fail("人员类别不能为空或人员类别异常");
            }
        }
//        if (prizeDto.getPrizeName() != null && !prizeDto.getPrizeName().trim().equals("")) {
//                return Result.fail("奖品名称不能为空");
//        }
        if (prizeDto.getPrizeType() != null) {
            if (!DataValidate.isValidPattern(prizeDto.getPrizeType().toString(), "[0-5]") || !DataValidate.isValidInt(prizeDto.getPrizeType())) {
                return Result.fail("奖品类型异常");
            }
        }
        return Result.success(prizeService.selectLikeMatching(prizeDto));
    }

    /**
     * 根据奖品id和用户类别查询
     * @param prizeId 奖品id
     * @param userCategory 用户类别
     * @return 返回统一结果处理类
     */
    @RequirePermission({31L})
    @GetMapping("/select/id")
    public Result selectById(@NotNull(message = "奖品id不能为空")@RequestParam long prizeId,@NotBlank(message = "用户类别不能为空") @RequestParam String userCategory){
       //数据校验
        if (!DataValidate.isValidLong(prizeId)) {
            return Result.fail("奖品id不正确");
        }
        if (userCategory != null && !userCategory.trim().equals("")) {
            if (!DataValidate.isValidPattern(userCategory, "^[1-3]$")) {
                return Result.fail("用户类别错误");
            }
        }

        //根据奖品id和用户类别获取
        PrizeDto prizeDto = prizeService.selectById(prizeId, userCategory);
        if(prizeDto == null){
            return Result.fail("查询失败");
        }
        return Result.success(prizeDto);
    }
}
