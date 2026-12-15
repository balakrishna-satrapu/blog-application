package com.balakrishna.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class RequestPostDto {
    @NotBlank(message = "Title is required")
    @Size(max = 150,message = "Title must not exceed 150 characters")
    private String title;

    @NotBlank(message = "Content is required")
    @Size(max = 20000, message = "Content must not exceed 20,000 characters")
    private String content;
}
