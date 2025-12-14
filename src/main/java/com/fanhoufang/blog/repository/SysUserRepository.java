package com.fanhoufang.blog.repository;

import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fanhoufang.blog.entity.po.SysUser;
import com.fanhoufang.blog.mapper.SysUserMapper;

@Repository
public class SysUserRepository extends ServiceImpl<SysUserMapper,SysUser> {

}