package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;

import java.util.List;

/**
 * @Classname PrizeService
 * @Description 奖品业务类
 * @Date 2023/10/30 11:13
 * @Created by Administrator
 */
public interface PrizeService {

    /**
     * 分页展示奖品
     *
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回分页对象 Pager
     */
    Pager<PrizeDto> selectPager(Integer page, Integer size);

    /**
     * 奖品信息修改
     *
     * @param prizeDto 奖品dto对象
     * @return 返回true则修改成功，返回false则修改失败
     */
    boolean updatePrize(PrizeDto prizeDto);

    /**
     * 添加奖品
     *
     * @param prizeDto 奖品dto对象
     * @return 返回true则添加成功，返回false则添加失败
     */
    boolean addPrize(PrizeDto prizeDto);

//    /**
//     * 删除奖品
//     *
//     * @param ids 根据奖品id删除
//     * @return 返回true则删除成功，返回false则删除失败
//     */
//    boolean deletePrize(long[] ids);
    /**
     * 删除奖品
     *
     * @param prizeDtoList 根据奖品id删除
     * @return 返回true则删除成功，返回false则删除失败
     */
    boolean deletePrize(List<PrizeDto> prizeDtoList);

    /**
     * 根据奖品名称、奖品类型、人员类别模糊匹配
     * @param prizeDto 奖品dto类
     * @return 奖品dto类集合
     */
    List<PrizeDto> selectLikeMatching(PrizeDto prizeDto);

    /**
     * 根据奖品id和用户类别获取
     * @param prizeId 奖品id
     * @param userCategory 用户类别获取
     * @return
     */
    PrizeDto selectById(long prizeId, String userCategory);

    /**
     * 根据用户账号查询对应所有奖品
     * @param prizeDto 奖品dto类
     * @return 奖品dto类集合
     */
    List<PrizeDto> selectPrizeDtoByUser(PrizeDto prizeDto, User user);

    /**
     * 根据奖品id查询奖品
     * @param prizeId 奖品id
     * @return 返回奖品对象
     */
    Prize selectByPrizeId(long prizeId);
}
