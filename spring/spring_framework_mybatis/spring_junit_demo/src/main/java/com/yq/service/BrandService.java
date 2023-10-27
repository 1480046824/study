package com.yq.service;


import com.yq.dao.BrandMapper;
import com.yq.pojo.Brand;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BrandService {
    //注入依赖brandMapper
    @Autowired
    private BrandMapper brandMapper;
    //执行方法selectByName
    public Brand selectByName(String name){
     return  brandMapper.selectByName(name);
    }
}
