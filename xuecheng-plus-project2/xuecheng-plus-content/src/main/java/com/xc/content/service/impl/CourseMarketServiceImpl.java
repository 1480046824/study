package com.xc.content.service.impl;

import com.xc.content.mapper.CourseMarketMapper;
import com.xc.content.pojo.CourseMarket;
import com.xc.content.service.CourseMarketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @CLassName :   CourseMarketServiceImpl
 * @description :
 * @Date :  2023/12/7 18:59
 * @Created BxSmecta
 */
@Service
public class CourseMarketServiceImpl implements CourseMarketService {

    @Autowired
    private CourseMarketMapper courseMarketMapper;

    @Override
    public boolean saveOrUpdate(CourseMarket courseMarket) {
        if(courseMarketMapper.selectCountById(courseMarket.getId()) <= 0){
            //添加营销信息
            courseMarketMapper.insertCourseMarket(courseMarket);
        }else{
            //修改营销信息
            courseMarketMapper.updateCourseMarket(courseMarket);
        }
        return true;
    }

    @Override
    public CourseMarket queryOne(long id) {
        return courseMarketMapper.selectById(id);
    }

    @Override
    public boolean removeById(long id) {
        return courseMarketMapper.delectById(id) < 0;
    }
}
