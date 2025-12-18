package com.nv.counsellor.service;

import com.nv.counsellor.dto.CounsellorRequestDto;
import com.nv.counsellor.dto.CounsellorResponseDto;
import com.nv.counsellor.dto.DashboardResponseDto;
import com.nv.counsellor.dto.LoginRequestDto;

public interface CounsellorService {
	
	public CounsellorResponseDto login(LoginRequestDto loginRequestDto);

	public void register(CounsellorRequestDto counsellorRequestDto);

	public DashboardResponseDto getDashboardInfo(Integer counsellorId);

}
