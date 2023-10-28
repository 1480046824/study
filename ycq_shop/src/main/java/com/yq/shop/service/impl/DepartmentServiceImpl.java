package com.yq.shop.service.impl;

import com.yq.shop.mapper.DepartmentMapper;
import com.yq.shop.mapper.UserDepartmentMapper;
import com.yq.shop.mapper.UserEducationMapper;
import com.yq.shop.mapper.UserMapper;
import com.yq.shop.pojo.Department;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.UserDepartment;
import com.yq.shop.pojo.dto.DepartmentDto;
import com.yq.shop.pojo.dto.UserDto;
import com.yq.shop.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;


@Service
//开启事务
@Transactional
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private UserDepartmentMapper userDepartmentMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserEducationMapper userEducationMapper;


    /**
     * 添加部门
     * @param departmentDto 部门dto类
     * @return 返回true则删除成功，返回true否则失败
     */
    @Override
    public boolean add(DepartmentDto departmentDto) {
        // 添加部门
        departmentMapper.add(departmentDto);
        // 数据处理
        UserDepartment userDepartment = new UserDepartment();
        BeanUtils.copyProperties(departmentDto, userDepartment);
        // userDepartment.setDepartmentId(departmentDto.getDepartmentId());
        // 添加部门管理人员
        userDepartmentMapper.add(userDepartment);
        log.debug("部门添加成功");
        return true;
    }

    /**
     * 删除部门
     * @param department 部门类
     * @return 返回true则删除成功，返回false则删除失败
     */
    public boolean delete(Department department) {
        // 删除部门
        if (departmentMapper.deleteByDepartmentId(department) > 0 &&
                // 删除部员
                userDepartmentMapper.deleteByDepartmentId(department.getDepartmentId()) > 0) {
            log.debug("部门删除成功");
            return true;
        }
        log.debug("部门删除失败");
        return false;
    }

    /**
     * 查询部门：查询同级，同上司的部门基本信息
     * @param departmentDto 部门dto类
     * @return 返回部门基础信息
     */
    @Override
    public List<DepartmentDto> selectBaseInfo(DepartmentDto departmentDto) {
        //查询同上司的部门id
        //TODO fix:这里查询应该传入 departmentDto.getUserParentAccount()
        List<Long> departmentIds = userDepartmentMapper.selectIsUPA(departmentDto.getUserParentAccount());
        if(departmentIds == null || departmentIds.size() <= 0){
            log.debug("查询同上司的部门id异常");
            return null;
        }
        //根据部门id查询同级的部门基本信息
        List<DepartmentDto> departmentBI = departmentMapper.selectBaseInfo(departmentDto.getDepartmentFatherId(), departmentIds);
        //根据账号查询上司姓名
        User user = userMapper.selectByAccount(departmentDto.getUserAccount());
        //将上司姓名放入部门基础信息中
        departmentBI.stream().forEach((s) -> {
            s.setUserParentName(user.getUserName());
        });
        //返回部门基础信息：DepartmentDto
        return departmentBI;
    }

    /**
     * 查询子部门信息
     * @param department 部门类
     * @return 返回子部门集合
     */
    @Override
    public List<Department> selectSDP(DepartmentDto department) {
        ArrayList<Department> departments = new ArrayList<>();
        List<Department> sonDepartments = getSonDepartment(department, departments);
        return sonDepartments;
    }

    /**
     * 获取所有子部们并处理
     * @param department 部门类
     * @param departments 要返回子部门集合
     * @return 返回子部门集合
     */
    private List<Department> getSonDepartment(Department department, List<Department> departments) {
        //退出条件
        if (department == null) {
            return null;
        }
        List<Department> sonDepartments = departmentMapper.selectByDepartmentFatherId(department);
        for (Department sonDepartment : sonDepartments) {
            departments.add(sonDepartment);
            getSonDepartment(sonDepartment, departments);
        }
        return departments;
    }

    /**
     * 查询子部门人员基本信息
     * @param department 部门类
     * @return 返回所有子部们人员集合
     */
    @Override
    public List<UserDto> selectSSPI(DepartmentDto department) {
        ArrayList<UserDto> departments = new ArrayList<>();
        List<UserDto> sonDepartmentPeoples = getSonPeople(department, departments);
        return sonDepartmentPeoples;
    }

    /**
     * 获取所有子部们人员并处理
     * @param department 部门类
     * @param departments 要返回的子部门集合
     * @return 返回所有子部们人员集合
     */
    private List<UserDto> getSonPeople(Department department, List<UserDto> departments) {
        //退出条件
        if (department == null) {
            return null;
        }
        //获取所有子部门
        List<Department> sonDepartments = departmentMapper.selectByDepartmentFatherId(department);
        for (Department sonDepartment : sonDepartments) {
            //获取该部门所有成员
            List<UserDepartment> sonUserDepartments = userDepartmentMapper.selectByDepartmentId(sonDepartment.getDepartmentId());
            //获取所有部门成员信息并处理
            for (UserDepartment sonUserDepartment : sonUserDepartments) {
                UserDto user = userMapper.selectByAccount(sonUserDepartment.getUserAccount());
                departments.add(user);
            }
            getSonPeople(sonDepartment, departments);
        }
        return departments;

    }

    /**
     * 更新部员
     * @param userDepartment 用户部门类
     * @return 返回true则更新成功，返回false则更新失败
     */
    @Override
    public boolean updateUserDepartment(UserDepartment userDepartment) {
        int i = userDepartmentMapper.updateByAccount(userDepartment);
        if (i <= 0) {
            log.debug("部员更新失败");
            return false;
        }
        log.debug("部员更新成功");
        return true;
    }

    /**
     * 查询部员
     * @param userDepartment 用户部门类
     * @return 返回用户部门类
     */
    @Override
    public UserDepartment selectUserDepartment(UserDepartment userDepartment) {
        UserDepartment ud = userDepartmentMapper.selectByUserAccount(userDepartment);
        return ud;
    }

    /**
     * 添加部员
     * @param userDepartment 用户部门实体类
     * @return true 则表示添加成功，false则表示失败
     */
    @Override
    public boolean addUserDepartment(UserDepartment userDepartment) {
        //验证部门是否存在
        if(departmentMapper.selectCountByDepartmentId(new Department(userDepartment.getDepartmentId())) <= 0){
           log.debug("部门不存在");
            return false;
        }
        //添加部员
        int add = userDepartmentMapper.add(userDepartment);
        if (add<=0){
            log.debug("用户部门添加失败");
            return false;
        }
        log.debug("用户添加成功");
        return true;
    }



}
