package com.fanhoufang.blog.entity.po;

import java.io.Serializable;

import lombok.Data;

/**
 * <p>
 * 
 * </p>
 *
 * @author fan
 * @since 2023-06-03
 */
@Data

public class Blog implements Serializable {

    private static final long serialVersionUID = 1L;


    private Integer blogId;

    private Integer userId;

    /**
     * 简介
     */
    private String introduction;

    /**
     * 正文
     */
    private String text;


}
