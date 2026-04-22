package com.learn.blog.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequest {
    @NotBlank(message = "分类名称不能为空")
    @Size(max = 50, message = "分类名称最多50字符")
    private String name;

    @Size(max = 200, message = "描述最多200字符")
    private String description;

    private Integer sortOrder = 0;
}
