package com.fanhoufang.blog.controller;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

    private final BookCategoryRepository bookCategoryRepository;

    private final SysUserRepository sUserRepository;

    @GetMapping("get")
    public BookCategory get(Long id) {
        return bookCategoryRepository.getById(id);
    }

    @GetMapping("getByuserId")
    public BookCategory getByuserId(Long id) {
        SysUser user = sUserRepository.getById(id);
        return bookCategoryRepository.getById(user.getStatus());

    }

    @GetMapping("toFile")
    public void toFile() {
        // 序列化
        bookCategoryRepository.list().parallelStream().forEach(b -> {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bookCategory." + b.getId()))) {
                // 等待10s
                out.writeObject(b);
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException("序列化失败: " + b.getId(), e);
            }
        });

        return;
    }

    @GetMapping("toFileExecutor")
    public String toFileExecutor() {
        // 序列化
        List<BookCategory> list = bookCategoryRepository.list();
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        for (BookCategory bookCategory : list) {
            executor.submit(() -> {
                // 序列化
                ObjectOutputStream out;
                try {
                    out = new ObjectOutputStream(new FileOutputStream("bookCategory" + bookCategory.getId() + ".ser"));
                    out.writeObject(bookCategory);
                    out.close();
                    log.info(bookCategory.toString());
                } catch (Exception e) {
                }
            });
        }
        return "已添加" + list.size() + "条数据序列化";
    }
}
