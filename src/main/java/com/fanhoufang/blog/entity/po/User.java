package com.fanhoufang.blog.entity.po;

import java.io.Serializable;

import lombok.Data;

/**
 * <p>
 * 
 * </p>
 *
 * @author fan
 * @since 2023-02-11
 */
@Data
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;
}
