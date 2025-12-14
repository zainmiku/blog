package com.fanhoufang.blog.controller;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fanhoufang.blog.mapper.SysUserMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class UserControllerTest {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Test
    void testErr() {

        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        for (int i = 0; i < 10; i++) {
            int FinalI = i;
            executor.submit(() -> {
                log.info("Task " + FinalI + " 在虚拟线程上运行");
                log.info("Task " + FinalI + " 虚拟线程工作完成。");
            });
        }

    }

    @Test
    void testTest() {
        Long selectCount = sysUserMapper.selectCount(null);
        log.info(selectCount.toString());
    }
}
