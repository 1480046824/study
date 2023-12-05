package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.RecordMapper;
import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.dto.RecordDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @Classname RecordServiceImpl
 * @Description
 * @Date 2023/11/20 16:38
 * @Created by Administrator
 */
@Service
public class RecordServiceImpl implements RecordService {
    @Autowired
    private RecordMapper recordMapper;
    @Autowired
    private PrizeService prizeService;

    @Override
    public Pager selectPager(Integer page, Integer size) {
        //构建查询参数
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("page", (page - 1) * size);
        params.put("size", size);

        List<RecordDto> list = recordMapper.selectPager(params);
        for (RecordDto recordDto : list) {
            //为奖品记录dto设置奖品名称
            recordDto.setPrizeName(prizeService.selectByPrizeId(recordDto.getPrizeId()).getPrizeName());
        }

        //构建分页参数
        Pager<RecordDto> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(list.size());
        pager.setData(list);
        pager.setTotal(recordMapper.selectAllCount());
        return pager;
    }

    @Override
    public Pager<RecordDto> selectLikeMatching(String userAccount, LocalDate daily,Integer page,Integer size) {

        //构建查询参数
        Integer page1  = (page - 1) * size;
        System.out.println(page1+"page1");
        System.out.println(size+"size");
        List<RecordDto> recordDtos = recordMapper.selectLikeMatching(userAccount, daily,page1,size);
        for (RecordDto recordDto : recordDtos) {
            recordDto.setPrizeName(prizeService.selectByPrizeId(recordDto.getPrizeId()).getPrizeName());
        }

        //构建分页参数
        Pager<RecordDto> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(recordDtos.size());
        pager.setData(recordDtos);
        pager.setTotal(recordMapper.selectCountByLikeMatching(userAccount,daily));
        return pager;
    }

    @Override
    public boolean deleteByIds(long[] ids) {
        if(recordMapper.deleteByIds(ids) <= 0){
            return false;
        }
        return true;
    }


}
