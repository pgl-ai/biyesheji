package com.learn.service;

import com.learn.entity.SysUser;
import com.learn.dto.UserLoginDTO;
import com.learn.dto.UserRegisterDTO;
import com.learn.vo.UserVO;

/**
 * 用户服务
 */
public interface SysUserService extends BaseService<SysUser> {
    // 登录
    UserVO login(UserLoginDTO dto);

    // 注册
    boolean register(UserRegisterDTO dto);

    // 修改密码
    boolean updatePwd(Long userId, String oldPwd, String newPwd);

    // 根据账号查询用户
    SysUser getByUsername(String username);
}