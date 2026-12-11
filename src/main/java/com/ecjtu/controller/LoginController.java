package com.ecjtu.controller;

import com.ecjtu.pojo.Entity.Emp;
import com.ecjtu.pojo.VO.LoginInfo;
import com.ecjtu.pojo.VO.Result;
import com.ecjtu.service.EmpService;
import com.ecjtu.utils.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/login")
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private EmpService empService;

    /**
     * 登录
     */
    @PostMapping
    public Result login(@RequestBody Emp emp) {
        log.info("登录: {}", emp);

        LoginInfo loginInfo = empService.login(emp);
        //登录成功
        if (loginInfo != null) {
            return Result.success(loginInfo);
        }
        //登录失败
        return Result.error("用户名或密码错误");
    }
}
