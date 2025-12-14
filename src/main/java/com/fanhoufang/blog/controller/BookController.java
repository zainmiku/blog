package com.fanhoufang.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanhoufang.blog.entity.po.BookCategory;
import com.fanhoufang.blog.entity.po.SysUser;
import com.fanhoufang.blog.repository.BookCategoryRepository;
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

@RestController
@RequestMapping("/book")
@Slf4j
@RequiredArgsConstructor // 为所有final字段生成构造器
public class BookController {

    private final BookCategoryRepository bookCategoryService;

    private final SysUserRepository sUserService;

    @GetMapping("get")
    public BookCategory get(Long id) {
        return bookCategoryService.getById(id);
    }

    @GetMapping("getByuserId")
    public BookCategory getByuserId(Long id) {
        SysUser user = sUserService.getById(id);
        return bookCategoryService.getById(user.getStatus());

    }
}
