package com.csg.auth.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ReqDto {



    @NotBlank(message = "uid为空")
    private String uid;

    @NotBlank(message = "serialNum为空")
    private String serialNum;
}
