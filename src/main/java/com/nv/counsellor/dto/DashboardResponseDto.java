package com.nv.counsellor.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponseDto {
	private long totalEnquiries;
	private long openEnquiries;
	private long enrolledEnquiries;
	private long lostEnquiries;
}
