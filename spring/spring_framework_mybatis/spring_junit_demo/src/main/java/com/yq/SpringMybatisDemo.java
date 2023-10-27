package com.yq;

import com.yq.config.SpringConfig;
import com.yq.pojo.Brand;
import com.yq.service.BrandService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 *spring整合mybatis：根据name查询Brand
 */
public class SpringMybatisDemo {
    public static void main(String[] args) {
        //创建容器
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(SpringConfig.class);
        //获取bean
        BrandService brandService = applicationContext.getBean(BrandService.class);
        Brand brand = brandService.selectByName("alibaba");
        System.out.println(brand);
    }
}
