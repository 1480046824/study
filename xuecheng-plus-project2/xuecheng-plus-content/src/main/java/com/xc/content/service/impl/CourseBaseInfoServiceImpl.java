package com.xc.content.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.xc.base.execption.XueChengException;
import com.xc.base.model.PageParams;
import com.xc.base.model.PageResult;
import com.xc.content.mapper.CourseBaseInfoMapper;
import com.xc.content.pojo.CourseBase;
import com.xc.content.pojo.CourseMarket;
import com.xc.content.pojo.dto.AddCourseDto;
import com.xc.content.pojo.dto.CourseBaseInfoDto;
import com.xc.content.pojo.dto.EditCourseDto;
import com.xc.content.pojo.dto.QueryCourseParamsDto;
import com.xc.content.service.CourseBaseInfoService;
import com.xc.content.service.CourseMarketService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.beans.Beans;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @CLassName :   ContentBaseInfoServiceImpl
 * @description :
 * @Date :  2023/12/5 16:57
 * @Created BxSmecta
 */
@Service
public class CourseBaseInfoServiceImpl implements CourseBaseInfoService {
    @Autowired
    private CourseBaseInfoMapper courseBaseInfoMapper;
    @Autowired
    private CourseMarketService courseMarketService;

    @Override
    public PageResult<CourseBase> queryCourseBaseList(PageParams pageParams, QueryCourseParamsDto queryCourseParams) {
        //构建分页请求参数
        long pageNo = pageParams.getPageNo();
        pageParams.setPageNo((pageParams.getPageNo() - 1) * pageParams.getPageSize());
        List<CourseBase> courseBaseList = courseBaseInfoMapper.selectList(pageParams, queryCourseParams);

        //构建分页返回对象
        PageResult<CourseBase> result = new PageResult<>();
        result.setPage(pageNo);
        result.setSize(new Long(courseBaseList.size()));
        result.setItems(courseBaseList);
        result.setTotal(courseBaseInfoMapper.selectCount(queryCourseParams));
        return result;
    }

    @Override
    public CourseBaseInfoDto createCourseBase(Long companyId, AddCourseDto addCourseDto) {
        //添加课程基本信息
        CourseBase courseBaseNew = new CourseBase();
        BeanUtils.copyProperties(addCourseDto,courseBaseNew);
        //设置审核状态
        courseBaseNew.setAuditStatus("202002");
        //设置发布状态
        courseBaseNew.setStatus("203001");
        //机构id
        courseBaseNew.setCompanyId(companyId);
        //添加时间
        courseBaseNew.setCreateDate(LocalDateTime.now());
        courseBaseInfoMapper.insertCourse(courseBaseNew);
        Long courseId = courseBaseNew.getId();
        //添加课程营销信息
        CourseMarket courseMarketNew = new CourseMarket();
        BeanUtils.copyProperties(addCourseDto,courseMarketNew);
        courseMarketNew.setId(courseId);
        saveCourseMarket(courseMarketNew);
        return getCourseBaseInfo(courseId);
    }

    private int saveCourseMarket(CourseMarket courseMarket) {
        String charge = courseMarket.getCharge();
        if(StringUtils.isBlank(charge)){
            XueChengException.cast("请设置收费规则");
        }
        if(charge.equals("201001")){
            Float price = courseMarket.getPrice();
            if(price == null || price.floatValue()<=0){
                XueChengException.cast("课程设置了收费价格不能为空且必须大于0");
            }
        }
        boolean b = courseMarketService.saveOrUpdate(courseMarket);
        return b?1:-1;

    }

    @Override
    public CourseBaseInfoDto getCourseBaseInfo(long courseId) {
        //根据id查询课程基础信息和课程营销信息
        CourseBase courseBase = courseBaseInfoMapper.selectById(courseId);
        CourseMarket courseMarket = courseMarketService.queryOne(courseId);
        //创建处理courseBaseInfoDto对象
        CourseBaseInfoDto courseBaseInfoDto = new CourseBaseInfoDto();
        BeanUtils.copyProperties(courseBase,courseBaseInfoDto);
        BeanUtils.copyProperties(courseMarket,courseBaseInfoDto);
        courseBaseInfoDto.setMtName(courseBase.getMt());
        courseBaseInfoDto.setStName(courseBase.getSt());
        return courseBaseInfoDto;
    }

    @Override
    public CourseBaseInfoDto updateCourseBase(Long companyId, EditCourseDto dto) {
        //本机构只能更改本机构的课程
        CourseBase courseBase = courseBaseInfoMapper.selectById(dto.getId());
        if(courseBase==null){
            XueChengException.cast("课程信息不能为空");
        }
        if(!companyId.equals(courseBase.getCompanyId())){
            XueChengException.cast("只允许修改本机构的课程");
        }
        CourseBase newCourseBase = new CourseBase();
        BeanUtils.copyProperties(dto,newCourseBase);
        courseBaseInfoMapper.updateById(newCourseBase);
        //更改课程营销信息
        CourseMarket courseMarket = new CourseMarket();
        BeanUtils.copyProperties(dto,courseMarket);
        courseMarketService.saveOrUpdate(courseMarket);
        return getCourseBaseInfo(dto.getId());
    }

    @Override
    public void delectCourse(Long companyId, Long courseId) {
        //本机构只能删除本机构的课程
        CourseBase courseBase = courseBaseInfoMapper.selectById(courseId);
        if(!companyId.equals(courseBase.getCompanyId())){
            XueChengException.cast("只允许删除本机构的课程");
        }
        courseBaseInfoMapper.deleteById(courseId);
        //删除课程营销信息
        courseMarketService.removeById(courseId);
        //删除课程教师信息
        //删除课程计划
    }
}
