package com.homework.backend.service;

import com.homework.backend.dto.LoginDTO;
import com.homework.backend.dto.LoginVO;
import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.User;

/**
 * 用户服务接口
 * 定义用户相关的业务操作
 */
public interface UserService {
    
    /**
     * 用户登录
     * @param loginDTO 登录信息
     * @return 登录结果
     */
    Result<LoginVO> login(LoginDTO loginDTO);
    
    /**
     * 用户注册
     * @param user 用户信息
     * @return 注册结果
     */
    Result<Void> register(User user);
    
    /**
     * 获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    Result<User> getUserInfo(Long id);
    
    /**
     * 分页查询用户列表
     * @param pageDTO 分页参数
     * @return 用户列表
     */
    Result<java.util.List<User>> getUserList(PageDTO pageDTO);
    
    /**
     * 添加用户
     * @param user 用户信息
     * @return 操作结果
     */
    Result<Void> addUser(User user);
    
    /**
     * 更新用户
     * @param user 用户信息
     * @return 操作结果
     */
    Result<Void> updateUser(User user);
    
    /**
     * 删除用户
     * @param id 用户ID
     * @return 操作结果
     */
    Result<Void> deleteUser(Long id);
    
    /**
     * 更新用户头像
     * @param userId 用户ID
     * @param avatar 头像路径
     * @return 操作结果
     */
    Result<Void> updateAvatar(Long userId, String avatar);
}
