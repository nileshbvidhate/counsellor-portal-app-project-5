package com.nv.counsellor.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nv.counsellor.dto.CounsellorRequestDto;
import com.nv.counsellor.dto.CounsellorResponseDto;
import com.nv.counsellor.dto.DashboardResponseDto;
import com.nv.counsellor.dto.EnquiryStatus;
import com.nv.counsellor.dto.LoginRequestDto;
import com.nv.counsellor.entity.Counsellor;
import com.nv.counsellor.entity.Enquiry;
import com.nv.counsellor.exception.BadCredentialsException;
import com.nv.counsellor.exception.DuplicateEmailException;
import com.nv.counsellor.exception.ResourceNotFoundException;
import com.nv.counsellor.mapper.CounsellorMapper;
import com.nv.counsellor.repository.CounsellorRepository;
import com.nv.counsellor.repository.EnquiryRepository;

@Service
public class CounsellorServiceImpl implements CounsellorService {

	@Autowired
	private CounsellorRepository counsellorRepo;
	
	@Autowired
	private CounsellorMapper counsellerMapper;
	
	@Autowired
	private EnquiryRepository enquiryRepo;
	
	@Override
	public CounsellorResponseDto login(LoginRequestDto loginRequestDto) {
		
		Counsellor counsellor = counsellorRepo.findByEmail(loginRequestDto.getEmail())
			.orElseThrow(() -> new ResourceNotFoundException("Counsellor not found"));
		
		if(!counsellor.getPwd().equals(loginRequestDto.getPwd()))
		{
			throw new BadCredentialsException("Invalid Credentials");
		}
		
		return counsellerMapper.mapToCounsellorResponseDto(counsellor);
	}

	@Override
	public void register(CounsellorRequestDto counsellorRequestDto) {
		
		Boolean existsByEmail = counsellorRepo.existsByEmail(counsellorRequestDto.getEmail());
		
		if(existsByEmail)
		{
			throw new DuplicateEmailException("Email already exists");
		}
		
		Counsellor counsellor = counsellerMapper.mapToCounsellorEntity(counsellorRequestDto);
		
		counsellorRepo.save(counsellor);
		
	}

	@Override
	public DashboardResponseDto getDashboardInfo(Integer counsellorId) {
		List<Enquiry> enquiries = enquiryRepo.findByCounsellorCounsellorId(counsellorId);
		
		int totalEnquiries = enquiries.size();
		
		Map<EnquiryStatus, Long> enquiriesCountMap = enquiries.stream()
				.collect(Collectors.groupingBy(Enquiry::getEnquiryStatus,Collectors.counting()));
		
		long openEnquiries = enquiriesCountMap.getOrDefault(EnquiryStatus.OPEN, 0L);
		long enrolledEnquiries = enquiriesCountMap.getOrDefault(EnquiryStatus.ENROLLED, 0L);
		long lostEnquiries = enquiriesCountMap.getOrDefault(EnquiryStatus.LOST, 0L);
		
//		DashboardResponseDto dashboardResponseDto = new DashboardResponseDto();
//		
//		dashboardResponseDto.setTotalEnquiries(totalEnquiries);
//		dashboardResponseDto.setOpenEnquiries(openEnquiries);
//		dashboardResponseDto.setEnrolledEnquiries(enrolledEnquiries);
//		dashboardResponseDto.setLostEnquiries(lostEnquiries);
//		
//		return dashboardResponseDto;
		
//		Instead of this use builder pattern
		
		 return DashboardResponseDto.builder()
				 .totalEnquiries(totalEnquiries)
				 .openEnquiries(openEnquiries)
				 .lostEnquiries(lostEnquiries)
				 .enrolledEnquiries(enrolledEnquiries)
				 .build();
		 //Note: To use the builder pattern we have to use the @Builder annotation for the DashboardResponseDto class
	}

}
