package com.fanhoufang.blog.controller;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanhoufang.blog.common.constant.ReturnCode;
import com.fanhoufang.blog.common.exception.BusinessException;
import com.fanhoufang.blog.entity.po.SysUser;
import com.fanhoufang.blog.repository.SysUserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author fan
 * @since 2023-02-11
 */
@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor // 为所有final字段生成构造器
public class UserController {

    private final SysUserRepository sUserRepository;

    @GetMapping(value = "test")
    public String test() {
        String rString = "test ok!";
        SysUser sysUser = new SysUser();
        sysUser.setId(111L);
        sysUser.setName(rString);
        log.info(sysUser.toString());
        // 序列化
        ObjectOutputStream out;
        try {
            out = new ObjectOutputStream(new FileOutputStream("sysUser.ser"));
            out.writeObject(sysUser);
            out.close();
            // 反序列化
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("sysUser.ser"));
            SysUser user = (SysUser) in.readObject();
            log.info(user.toString());
            in.close();
        } catch (Exception e) {
        }

        return rString;
    }

    @GetMapping("err")
    public String err() {
        throw new BusinessException(ReturnCode.CD999);
    }

    @GetMapping("get")
    public Long get() {
        Long selectCount = sUserRepository.count();
        sUserRepository.lambdaQuery().eq(s -> s.getSex(), 1).one();
        return selectCount;
    }
}
