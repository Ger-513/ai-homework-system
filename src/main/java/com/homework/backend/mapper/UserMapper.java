package com.homework.backend.mapper;

import com.homework.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户数据访问层
 * 处理用户相关的数据库操作
 */
@Mapper
public interface UserMapper {
    
    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户对象
     */
    User selectByUsername(@Param("username") String username);
    
    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User selectById(@Param("id") Long id);
    
    /**
     * 分页查询用户列表
     * @param keyword 关键词
     * @param role 角色
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 用户列表
     */
    List<User> selectList(@Param("keyword") String keyword, @Param("role") Integer role, 
                          @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    /**
     * 统计用户总数
     * @param keyword 关键词
     * @param role 角色
     * @return 总数
     */
    Long countList(@Param("keyword") String keyword, @Param("role") Integer role);
    
    /**
     * 插入用户
     * @param user 用户对象
     * @return 影响行数
     */
    int insert(User user);
    
    /**
     * 更新用户
     * @param user 用户对象
     * @return 影响行数
     */
    int update(User user);
    
    /**
     * 删除用户
     * @param id 用户ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
    
    /**
     * 统计各角色用户数量
     * @return 统计结果
     */
    List<java.util.Map<String, Object>> countByRole();
    
    /**
     * 统计用户总数
     * @return 总数
     */
    Long countAll();
}
