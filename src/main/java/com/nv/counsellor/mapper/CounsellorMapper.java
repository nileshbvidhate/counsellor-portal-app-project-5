package com.nv.counsellor.mapper;

import org.springframework.stereotype.Component;

import com.nv.counsellor.dto.CounsellorRequestDto;
import com.nv.counsellor.dto.CounsellorResponseDto;
import com.nv.counsellor.entity.Counsellor;

@Component
public class CounsellorMapper {
	
	public Counsellor mapToCounsellorEntity(CounsellorRequestDto counsellorRequestDto)
	{
		Counsellor counsellor = new Counsellor();
		
		counsellor.setName(counsellorRequestDto.getName());
        counsellor.setEmail(counsellorRequestDto.getEmail());
        counsellor.setPwd(counsellorRequestDto.getPwd());
        counsellor.setPhoneNumber(counsellorRequestDto.getPhoneNumber());
		
		return counsellor;
	}
	
	public CounsellorResponseDto mapToCounsellorResponseDto(Counsellor counsellor)
	{
		CounsellorResponseDto dto = new CounsellorResponseDto();
		
		dto.setCounsellorId(counsellor.getCounsellorId());
		dto.setName(counsellor.getName());
		dto.setEmail(counsellor.getEmail());
		dto.setPhoneNumber(counsellor.getPhoneNumber());
		
		return dto;
	}
}
