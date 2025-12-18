package com.nv.counsellor.dto;

import lombok.Data;

@Data
public class EnquiryFilterRequestDto {
	private ClassMode classMode;

	private Integer courseId;

	private EnquiryStatus enqStatus;
}
