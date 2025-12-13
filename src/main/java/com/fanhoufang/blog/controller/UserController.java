package com.fanhoufang.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanhoufang.blog.common.constant.ReturnCode;
import com.fanhoufang.blog.common.exception.BusinessException;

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
public class UserController {

    @GetMapping("test")
    public String test() {
        String rString = "test ok!";
        return rString;
    }

    @GetMapping("err")
    public String err() {
        throw new BusinessException(ReturnCode.CD999);
    }
}
