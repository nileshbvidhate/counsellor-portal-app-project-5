package com.nv.counsellor.dto;

import lombok.Data;

@Data
public class CounsellorRequestDto {

    private String name;

    private String email;

    private String pwd;

    private String phoneNumber;
}
