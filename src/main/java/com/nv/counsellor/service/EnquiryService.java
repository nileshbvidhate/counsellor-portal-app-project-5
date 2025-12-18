package com.nv.counsellor.service;

import java.util.List;
import com.nv.counsellor.dto.EnquiryFilterRequestDto;
import com.nv.counsellor.dto.EnquiryRequestDto;
import com.nv.counsellor.dto.EnquiryResponseDto;

public interface EnquiryService {

	public boolean insertEnquiry(EnquiryRequestDto enquiryRequestDto);

	public List<EnquiryResponseDto> getEnquiriesByCounsellorId(Integer counsellorId);

	public List<EnquiryResponseDto> getEnquiriesWithFilterUsingQBE(EnquiryFilterRequestDto filterDto, Integer counsellorId);
	
	public List<EnquiryResponseDto> getEnquiriesWithFilterUsingSpecification(EnquiryFilterRequestDto filterDto, Integer counsellorId);

	public EnquiryResponseDto getEnquiryById(Integer enqId);

	public EnquiryResponseDto updateEnquiry(EnquiryRequestDto enquiryRequestDto, Integer enquiryId);
	
	public void deleteEnquiry(Integer enquiryId);
}	
