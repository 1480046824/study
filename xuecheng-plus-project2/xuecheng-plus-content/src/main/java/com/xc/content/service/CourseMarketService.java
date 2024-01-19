package com.xc.content.service;


import com.xc.content.pojo.CourseMarket;

public interface CourseMarketService {
    /**
     * 保存或更新课程yi
     * @param courseMarket
     * @return CourseMarket对象
     */
    boolean saveOrUpdate(CourseMarket courseMarket);

    /**
     * 根据课程营销id查询课程营销
     * @param id 课程营销id
     * @return  CourseMarket对象
     */
    CourseMarket queryOne(long id);

    /**
     * 根据课程营销id删除
     * @param id 课程营销id
     * @return 删除成功返回true，删除失败返回false
     */
    boolean removeById(long id);
}
