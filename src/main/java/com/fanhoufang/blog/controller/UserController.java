package com.fanhoufang.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanhoufang.blog.common.constant.ReturnCode;
import com.fanhoufang.blog.common.exception.BusinessException;
import com.fanhoufang.blog.entity.po.SysUser;
import com.fanhoufang.blog.service.SysUserService;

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

    private final SysUserService sUserService;

    // 如果只有一个构造器，可以省略@Autowired
    public UserController(SysUserService sUserService) {
        this.sUserService = sUserService;
    }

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
        sUserService.lambdaQuery().eq(s->s.getName(), "小明").one();
        return selectCount;
    }
}
