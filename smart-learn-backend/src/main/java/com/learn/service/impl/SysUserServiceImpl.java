package com.learn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.common.Constant;
import com.learn.entity.SysUser;
import com.learn.entity.SysUserRole;
import com.learn.mapper.SysUserMapper;
import com.learn.mapper.SysUserRoleMapper;
import com.learn.dto.UserLoginDTO;
import com.learn.dto.UserRegisterDTO;
import com.learn.service.SysUserService;
import com.learn.utils.JwtUtil;
import com.learn.utils.RedisUtil;
import com.learn.vo.UserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 用户服务实现
 */
@Service
public class SysUserServiceImpl extends BaseServiceImpl<SysUser, SysUserMapper> implements SysUserService {
    @Resource
    private PasswordEncoder passwordEncoder;
    @Resource
    private JwtUtil jwtUtil;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    public UserVO login(UserLoginDTO dto) {
        // 1. 查询用户
        SysUser user = this.getByUsername(dto.getUsername());
        if (user == null) {
            throw new BadCredentialsException("账号不存在");
        }

        // 2. 校验密码
        boolean match = passwordEncoder.matches(dto.getPassword(), user.getPassword());
        if (!match){
            throw new BadCredentialsException("密码错误");
        }

        // 3. 校验用户类型
        if (!dto.getUserType().equals(user.getIdentifyType().toString())) {
            throw new AccessDeniedException("用户类型不匹配");
        }

        // 4. 生成JWT
        String roleCode = user.getIdentifyType() == 1 ? "ROLE_STUDENT" :
                (user.getIdentifyType() == 2 ? "ROLE_TEACHER" : "ROLE_ADMIN");
        String token = jwtUtil.generateToken(user.getUserId(), user.getUsername(), roleCode);

        // 5. 存入Redis
        redisUtil.set(Constant.REDIS_KEY_JWT + user.getUsername(), token, 86400L);

        // 6. 返回
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        vo.setToken(token);
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean register(UserRegisterDTO dto) {
        // 1. 校验账号是否存在
        if (this.getByUsername(dto.getUsername()) != null) {
            throw new RuntimeException("账号已存在");
        }

        // 2. 校验密码一致性
        if (!dto.getPassword().equals(dto.getConfirmPwd())) {
            throw new RuntimeException("两次密码不一致");
        }
        // 3. 新增用户
        SysUser user = new SysUser();
        BeanUtils.copyProperties(dto, user);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setAvatar("/avatar/default.jpg");
        this.save(user);
        // 4. 分配默认角色
        SysUserRole userRole = new SysUserRole();
        userRole.setUserId(user.getUserId());
        // 学生→1，教师→2，管理员→3（角色ID对应初始化数据）
        userRole.setRoleId(Long.parseLong(dto.getIdentifyType().toString()));
        sysUserRoleMapper.insert(userRole);
        return true;
    }

    @Override
    public boolean updatePwd(Long userId, String oldPwd, String newPwd) {
        SysUser user = this.getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!passwordEncoder.matches(oldPwd, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }
        user.setPassword(passwordEncoder.encode(newPwd));
        return this.updateById(user);
    }

    @Override
    public SysUser getByUsername(String username) {
        return baseMapper.selectOne(
                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username)
        );
    }
}