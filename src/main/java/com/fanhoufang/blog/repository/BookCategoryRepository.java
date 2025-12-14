package com.fanhoufang.blog.repository;

import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fanhoufang.blog.entity.po.BookCategory;
import com.fanhoufang.blog.mapper.BookCategoryMapper;

@Repository
public class BookCategoryRepository extends ServiceImpl<BookCategoryMapper, BookCategory> {

}
