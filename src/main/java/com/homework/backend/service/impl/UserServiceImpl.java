package com.homework.backend.service.impl;

import com.homework.backend.dto.LoginDTO;
import com.homework.backend.dto.LoginVO;
import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.User;
import com.homework.backend.exception.BusinessException;
import com.homework.backend.mapper.UserMapper;
import com.homework.backend.service.UserService;
import com.homework.backend.utils.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 用户服务实现类
 * 实现用户相关的业务逻辑
 */
@Service
public class UserServiceImpl implements UserService {
    
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Override
    public Result<LoginVO> login(LoginDTO loginDTO) {
        log.info("用户登录：{}", loginDTO.getUsername());
        
        User user = userMapper.selectByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new BusinessException("用户名不存在");
        }
        
        String password = DigestUtils.md5DigestAsHex(loginDTO.getPassword().getBytes(StandardCharsets.UTF_8));
        if (!password.equals(user.getPassword())) {
            throw new BusinessException("密码错误");
        }
        
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new BusinessException("账号已被禁用");
        }
        
        String token = jwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole());
        
        LoginVO loginVO = new LoginVO();
        loginVO.setId(user.getId());
        loginVO.setUsername(user.getUsername());
        loginVO.setRealName(user.getRealName());
        loginVO.setAvatar(user.getAvatar());
        loginVO.setRole(user.getRole());
        loginVO.setToken(token);
        
        log.info("用户登录成功: {}", user.getUsername());
        return Result.success(loginVO);
    }
    
    @Override
    public Result<Void> register(User user) {
        log.info("用户注册: {}", user.getUsername());
        
        User existUser = userMapper.selectByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        String password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes(StandardCharsets.UTF_8));
        user.setPassword(password);
        user.setStatus(1);
        
        userMapper.insert(user);
        log.info("用户注册成功: {}", user.getUsername());
        return Result.success();
    }
    
    @Override
    public Result<User> getUserInfo(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setPassword(null);
        return Result.success(user);
    }
    
    @Override
    public Result<List<User>> getUserList(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<User> users = userMapper.selectList(pageDTO.getKeyword(), pageDTO.getStatus(), offset, pageDTO.getPageSize());
        Long total = userMapper.countList(pageDTO.getKeyword(), pageDTO.getStatus());
        
        users.forEach(u -> u.setPassword(null));
        return Result.success(users, total);
    }
    
    @Override
    public Result<Void> addUser(User user) {
        log.info("添加用户: {}", user.getUsername());
        
        User existUser = userMapper.selectByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        String password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes(StandardCharsets.UTF_8));
        user.setPassword(password);
        user.setStatus(1);
        
        userMapper.insert(user);
        log.info("添加用户成功: {}", user.getUsername());
        return Result.success();
    }
    
    @Override
    public Result<Void> updateUser(User user) {
        log.info("更新用户: {}", user.getId());
        
        User existUser = userMapper.selectById(user.getId());
        if (existUser == null) {
            throw new BusinessException("用户不存在");
        }
        
        userMapper.update(user);
        log.info("更新用户成功: {}", user.getId());
        return Result.success();
    }
    
    @Override
    public Result<Void> deleteUser(Long id) {
        log.info("删除用户: {}", id);
        
        userMapper.delete(id);
        log.info("删除用户成功: {}", id);
        return Result.success();
    }
    
    @Override
    public Result<Void> updateAvatar(Long userId, String avatar) {
        log.info("更新用户头像: {}", userId);
        
        User user = new User();
        user.setId(userId);
        user.setAvatar(avatar);
        userMapper.update(user);
        
        log.info("更新用户头像成功: {}", userId);
        return Result.success();
    }
}
