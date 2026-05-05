package com.example.mentalhealth.controller;

import com.example.mentalhealth.common.Result;
import com.example.mentalhealth.entity.UserEntity;
import com.example.mentalhealth.service.UserService;
import com.example.mentalhealth.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/current")
    public Result getCurrentUser() {
        try {
            // 从 SecurityContext 中获取当前用户
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            UserEntity user = userService.findByUsername(username);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error("获取用户信息失败: " + e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result updateUser(@RequestBody UpdateRequest request) {
        try {
            // 从 SecurityContext 中获取当前用户
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            UserEntity user = userService.findByUsername(username);

            // 更新用户信息
            if (request.getName() != null) {
                user.setName(request.getName());
            }
            if (request.getEmail() != null) {
                user.setEmail(request.getEmail());
            }
            if (request.getPhone() != null) {
                user.setPhone(request.getPhone());
            }

            userService.update(user);

            return Result.success("更新成功");
        } catch (Exception e) {
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    @PutMapping("/change-password")
    public Result changePassword(@RequestBody ChangePasswordRequest request) {
        try {
            // 从 SecurityContext 中获取当前用户
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            UserEntity user = userService.findByUsername(username);

            // 验证旧密码
            if (!userService.checkPassword(user, request.getOldPassword())) {
                return Result.error("旧密码错误");
            }

            // 更新密码
            user.setPassword(request.getNewPassword());
            userService.update(user);

            return Result.success("密码修改成功");
        } catch (Exception e) {
            return Result.error("密码修改失败: " + e.getMessage());
        }
    }

    public static class UpdateRequest {
        private String name;
        private String email;
        private String phone;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }

    public static class ChangePasswordRequest {
        private String oldPassword;
        private String newPassword;

        public String getOldPassword() {
            return oldPassword;
        }

        public void setOldPassword(String oldPassword) {
            this.oldPassword = oldPassword;
        }

        public String getNewPassword() {
            return newPassword;
        }

        public void setNewPassword(String newPassword) {
            this.newPassword = newPassword;
        }
    }
}
