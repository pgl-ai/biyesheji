package com.learn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.common.Result;
import com.learn.dto.RolePermDTO;
import com.learn.dto.UserForgetPwdDTO;
import com.learn.dto.UserLoginDTO;
import com.learn.dto.UserRegisterDTO;
import com.learn.entity.SysRolePermission;
import com.learn.entity.SysUser;
import com.learn.service.SysRolePermissionService;
import com.learn.service.SysUserService;
import com.learn.utils.PasswordUtil;
import com.learn.vo.UserVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户模块Controller（登录/注册/改密码/个人信息）
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private SysUserService sysUserService;

    @Resource
    private SysRolePermissionService sysRolePermissionService;

    @Resource
    private PasswordUtil passwordUtil;

    // 登录
    @PostMapping("/login")
    public Result<UserVO> login(@Valid @RequestBody UserLoginDTO dto) {
        return Result.success(sysUserService.login(dto));
    }

    // 注册
    @PostMapping("/register")
    public Result<Boolean> register(@Valid @RequestBody UserRegisterDTO dto) {
        return Result.success(sysUserService.register(dto));
    }

    // 修改密码
    @PutMapping("/update-pwd")
    public Result<Boolean> updatePwd(@RequestParam Long userId,
                                     @RequestParam String oldPwd,
                                     @RequestParam String newPwd) {
        return Result.success(sysUserService.updatePwd(userId, oldPwd, newPwd));
    }

    // 获取用户信息
    @GetMapping("/info/{userId}")
    public Result<UserVO> getUserInfo(@PathVariable Long userId) {
        UserVO vo = new UserVO();
        // 实际开发中补充用户信息查询逻辑
        return Result.success(vo);
    }

    // 密码找回（论文3.2.2学生端需求）
    @PostMapping("/forget-pwd")
    public Result<Boolean> forgetPwd(@RequestBody @Valid UserForgetPwdDTO dto) {
        // 简化实现：实际需结合邮箱/手机验证码，此处模拟逻辑
        SysUser user = sysUserService.getByUsername(dto.getUsername());
        if (user == null) {
            return Result.error("账号不存在");
        }
        // 密码重置为默认123456（加密后）
        user.setPassword(passwordUtil.encode("123456"));
        return Result.success(sysUserService.updateById(user));
    }

    // 管理员-自定义角色权限分配（论文3.2.3管理员端需求）
    @PostMapping("/admin/role/assign-perm")
    public Result<Boolean> assignRolePerm(@RequestBody RolePermDTO dto) {
        // 批量分配角色-权限关联
        sysRolePermissionService.remove(
                new LambdaQueryWrapper<SysRolePermission>().eq(SysRolePermission::getRoleId, dto.getRoleId())
        );
        List<SysRolePermission> list = dto.getPermIds().stream().map(permId -> {
            SysRolePermission rp = new SysRolePermission();
            rp.setRoleId(dto.getRoleId());
            rp.setPermId(permId);
            return rp;
        }).collect(Collectors.toList());
        return Result.success(sysRolePermissionService.saveBatch(list));
    }
}