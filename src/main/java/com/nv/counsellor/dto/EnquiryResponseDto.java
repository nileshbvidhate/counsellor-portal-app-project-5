package com.nv.counsellor.dto;

import lombok.Data;

@Data
public class EnquiryResponseDto {

    private Integer enquiryId;

    private String studentName;

    private String studentPhoneNumber;

    private String classMode;

    private String enquiryStatus;

    private Integer courseId;

    private String courseName;  

    private Integer counsellorId;
}
