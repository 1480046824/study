package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * @Classname PrizeMapper
 * @Description 奖品mapper类
 * @Date 2023/10/30 11:27
 * @Created by Administrator
 */
@Mapper
public interface PrizeMapper {

    /**
     * 奖品分页查询
     * @param  params 分页参数
     * @return 返回奖品dto对象
     */
    List<PrizeDto> selectPager(Map<String,Object> params);

    /**
     * 查询奖品总条数
     * @return 返回luck_draw_prize表总条数
     */
    long selectCountAll();

    /**
     * 根据奖品id修改
     *@param prizeDto 奖品Dto对象
     * @return 返回luck_draw_prize表改变条数
     */
    int updateByPrizeId(PrizeDto prizeDto);

    /**
     * 添加奖品
     * @param prizeDto 奖品Dto对象
     * @return 返回luck_draw_prize表改变条数
     */
    int addPrize(PrizeDto prizeDto);

    /**
     * 根据奖品名称查询
     * @param prizeName  奖品名称
     * @return 返回奖品dto对象
     */
    PrizeDto selectByPrizeName(String prizeName);

    /**
     * 根据奖品id删除
     * @param ids 奖品id
     * @return 返回luck_draw_prize表改变条数
     */
    int deleteByPrizeId(long[] ids);

    /**
     * 根据奖品名称、奖品类型模糊匹配
     * @param prizeDto 奖品Dto对象
     * @return 返回奖品dto对象集合
     */
    List<PrizeDto> selectLikeMatching(PrizeDto prizeDto);

    /**
     * 奖品查询
     * @return 返回奖品dto对象
     */
    List<PrizeDto> selectAll();

    /**
     * 根据奖品id查询
     * @param prizeId 奖品id
     * @return 返回奖品对象
     */
    Prize selectByPrizeId(Long prizeId);
}
