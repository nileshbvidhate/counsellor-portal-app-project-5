package com.nv.counsellor.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class EnquiryRequestDto {
	@NotBlank(message = "Student Name is required")
    private String studentName;

    @NotBlank(message = "Phone Number is required")
    private String studentPhoneNumber;

    @NotNull(message = "Class Mode is required")
    private ClassMode classMode;

    @NotNull(message = "Enquiry Status is required")
    private EnquiryStatus enquiryStatus;

    @NotNull(message = "Course selection is required")
    private Integer courseId;

    private Integer counsellorId; // optional, set from session
}
