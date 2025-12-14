package com.fanhoufang.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanhoufang.blog.common.constant.ReturnCode;
import com.fanhoufang.blog.common.exception.BusinessException;
import com.fanhoufang.blog.repository.SysUserRepository;

import lombok.RequiredArgsConstructor;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author fan
 * @since 2023-02-11
 */

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor // 为所有final字段生成构造器
public class UserController {

    private final SysUserRepository sUserService;

    @GetMapping(value = "test")
    public String test() {
        String rString = "test ok!";
        return rString;
    }

    @GetMapping("err")
    public String err() {
        throw new BusinessException(ReturnCode.CD999);
    }

    @GetMapping("get")
    public Long get() {
        Long selectCount = sUserService.count();
        sUserService.lambdaQuery().eq(s -> s.getName(), "小明").one();
        return selectCount;
    }
}
