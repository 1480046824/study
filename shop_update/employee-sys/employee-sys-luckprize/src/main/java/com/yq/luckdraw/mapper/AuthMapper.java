package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.Auth;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AuthMapper {
    /**
     * 根据权限类别范围查询
     * @param authClass 权限类别
     * @return 返回小于authClass的所有权限
     */
    List<Auth>  selectLessAuthClass(Integer authClass);

    /**
     * 分页查询
     * @param params 分页查询参数
     * @return 返回权限对象集合
     */
    List<Auth> selectPager(Map<String, Object> params);

    /**
     *  查询s_auth表所有条数
     * @return 返回s_auth表所有条数
     */
    long selectAllCount();

    /**
     * 添加权限
     * @param auth 权限对象
     * @return 返回s_auth表改变条数
     */
    int addAuth(Auth auth);

//    /**
//     * 删除权限
//     * @param ids 权限ids
//     * @return 返回s_auth表改变条数
//     */
//    int deleteByIds(long[] ids);

    /**
     * 删除权限（逻辑删除）
     * @param ids 权限ids
     * @return 返回s_auth表改变条数
     */
    int deleteByIds(long[] ids);


    /**
     * 模糊匹配查询
     * @param authName 权限名称
     * @return 返回权限对象
     */
    List<Auth> selectLikeMatching(String authName);

    /**
     * 更新权限
     * @param auth 权限对象
     * @return 返回s_auth表改变条数
     */
    int updateById(Auth auth);

    /**
     * 根据权限id查询
     * @param authId 权限id
     * @return 返回权限对象
     */
    Auth selectByAuthId(Long authId);
}
