package com.example.bookmanagement.entity;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 图书实体类
 */
@Data
public class Book {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 书号
     */
    @NotBlank(message = "书号不能为空")
    @Size(max = 50, message = "书号长度不能超过50个字符")
    private String bookNumber;

    /**
     * 书名
     */
    @NotBlank(message = "书名不能为空")
    @Size(max = 200, message = "书名长度不能超过200个字符")
    private String bookName;

    /**
     * 作者
     */
    @NotBlank(message = "作者不能为空")
    @Size(max = 100, message = "作者长度不能超过100个字符")
    private String author;

    /**
     * 价格
     */
    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.0", message = "价格必须大于等于0")
    @Digits(integer = 8, fraction = 2, message = "价格格式不正确")
    private BigDecimal price;

    /**
     * 出版社
     */
    @NotBlank(message = "出版社不能为空")
    @Size(max = 100, message = "出版社长度不能超过100个字符")
    private String publisher;

    /**
     * 摘要
     */
    @Size(max = 1000, message = "摘要长度不能超过1000个字符")
    private String summary;

    /**
     * 类别
     */
    @NotBlank(message = "类别不能为空")
    @Size(max = 50, message = "类别长度不能超过50个字符")
    private String category;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
