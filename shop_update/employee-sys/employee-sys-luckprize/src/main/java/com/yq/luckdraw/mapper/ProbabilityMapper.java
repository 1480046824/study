package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.Probability;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Classname ProbabilityMapper
 * @Description
 * @Date 2023/10/30 11:45
 * @Created by Administrator
 */
@Mapper
public interface ProbabilityMapper {
    /**
     * 根据奖品id查询奖品概率
     * @param prizeId 奖品id
     * @return 返回奖品概率对象
     */
    List<Probability> selectByPrizeId(Long prizeId);

    /**
     * 根据奖品id和用户类别修改
     * @param prizeDto 奖品dto对象
     * @return  返回luck_draw_probability表改变条数
     */
    int updateByPrizeIdAndUserCateory(PrizeDto prizeDto);

    /**
     * 添加奖品概率
     * @param prizeDto 奖品dto对象
     * @return 返回luck_draw_probability表改变条数
     */
    int addProbability(PrizeDto prizeDto);

    /**
     * 根据奖品id删除
     * @param ids 奖品id
     * @return 返回luck_draw_probability表改变条数
     */
    int deleteByPrizeId(long[] ids);

    /**
     *根据人员类别和奖品id查找
     * @param prizeDto 奖品dto对象
     * @return 返回奖品概率对象
     */
    Probability selectByPrizeIdAndUserCategory(PrizeDto prizeDto);

    /**
     *根据人员类别查找
     * @param prizeDto 奖品dto对象
     * @return 返回奖品概率对象
     */
    List<Probability> selectByUserCategory(PrizeDto prizeDto);

    /**
     * 根据奖品id和用户类别删除
     *
     * @param prizeDto 奖品Dto
     * @return 返回luck_draw_probability表改变条数
     */
    int deleteByPrizeIdAndUserCategory(PrizeDto prizeDto);
}
