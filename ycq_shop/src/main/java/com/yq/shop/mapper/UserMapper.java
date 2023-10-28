package com.yq.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.shop.pojo.User;
import com.yq.shop.pojo.dto.UserDto;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 保存user
     * @param user
     * @return
     */
    @CacheEvict(value = "user",allEntries = true)
    Integer save(User user);
    /**
     * 根据账号查询user
     * @param account
     * @return
     */
    @Cacheable(value = "user",key = "user_+#account")
     UserDto selectByAccount(String account);

    /**
     * 根据id查询user
     * @param id
     * @return
     */
    @Cacheable(value = "user",key = "user_+#id")
    User selectById(Long id);

    /**
     * 根据userName查询user
     */
    @Cacheable(value = "user",key = "user_+#userName")
     User selectByUserName(String userName);

    /**
     * 更新信息根据id
     */
    @CacheEvict(value = "user",key = "user_+#user.userId")
    int updateById(User user);

    /**
     * 分页查询
     */
    List<User> findUserByPage(Map<String, Object> map);

    /**
     * 查询User表总条数
     */
    @Cacheable(value = "user",key = "user_count_all")
    long findUserCount();
}
