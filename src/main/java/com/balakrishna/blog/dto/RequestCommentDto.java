package com.balakrishna.blog.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class RequestCommentDto {
    @NotBlank(message = "Name is required")
    @Size(max = 150,message = "Name must not exceed 150 characters")
    private String name;

    @NotBlank(message = "email is required")
    @Size(max = 150,message = "email must not exceed 150 characters")
    private String email;

    @NotBlank(message = "comment is required")
    private String comment;
}
