package com.nv.counsellor.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import com.nv.counsellor.dto.EnquiryFilterRequestDto;
import com.nv.counsellor.dto.EnquiryRequestDto;
import com.nv.counsellor.dto.EnquiryResponseDto;
import com.nv.counsellor.entity.Counsellor;
import com.nv.counsellor.entity.Course;
import com.nv.counsellor.entity.Enquiry;
import com.nv.counsellor.exception.BadRequestException;
import com.nv.counsellor.exception.ResourceNotFoundException;
import com.nv.counsellor.mapper.EnquiryMapper;
import com.nv.counsellor.repository.CounsellorRepository;
import com.nv.counsellor.repository.CourseRepository;
import com.nv.counsellor.repository.EnquiryRepository;

@Service
public class EnquiryServiceImpl implements EnquiryService {

	@Autowired
	private CounsellorRepository counsellorRepo;

	@Autowired
	private CourseRepository courseRepo;

	@Autowired
	private EnquiryMapper enquiryMapper;

	@Autowired
	private EnquiryRepository enquiryRepo;

	@Override
	public boolean insertEnquiry(EnquiryRequestDto enquiryRequestDto) {

		Counsellor counsellor = counsellorRepo.findById(enquiryRequestDto.getCounsellorId())
				.orElseThrow(() -> new ResourceNotFoundException("Counsellor not found"));

		Course course = courseRepo.findById(enquiryRequestDto.getCourseId())
				.orElseThrow(() -> new ResourceNotFoundException("Course not found"));

		Enquiry enquiry = enquiryMapper.mapToEntity(enquiryRequestDto, counsellor, course);

		// Save entity
		enquiryRepo.save(enquiry);

		return true;
	}

	@Override
	public List<EnquiryResponseDto> getEnquiriesByCounsellorId(Integer counsellorId) {
		List<Enquiry> enquiries = enquiryRepo.findByCounsellorCounsellorId(counsellorId);

		return enquiries.stream().map((enq) -> enquiryMapper.mapToResponseDto(enq)).toList();
	}
	
	
	// -------------------------------------------Filter Using Query By
	// Example------------------------------------
	@Override
	public List<EnquiryResponseDto> getEnquiriesWithFilterUsingQBE(EnquiryFilterRequestDto enquiryFilterRequestDto,
			Integer counsellorId) {

		if (counsellorId == null) {
			throw new BadRequestException("Counsellor id is required");
		}

		Enquiry enquiry = new Enquiry();

		Counsellor counsellor = counsellorRepo.findById(counsellorId)
				.orElseThrow(() -> new ResourceNotFoundException("Counsellor not found"));

		// mandatory filter
		enquiry.setCounsellor(counsellor);

		// optional filter with DB hit → null check required cumpulsory because
		// findById(null) throws runtime exception
		if (enquiryFilterRequestDto.getCourseId() != null) {
			Course course = courseRepo.findById(enquiryFilterRequestDto.getCourseId())
					.orElseThrow(() -> new ResourceNotFoundException("Course not Found"));

			enquiry.setCourse(course);
		}

		// optional simple fields → null check Not required (optional)
		if (enquiryFilterRequestDto.getClassMode() != null) {
			enquiry.setClassMode(enquiryFilterRequestDto.getClassMode());
		}
		// optional simple fields → null check Not required (optional)
		if (enquiryFilterRequestDto.getEnqStatus() != null) {
			enquiry.setEnquiryStatus(enquiryFilterRequestDto.getEnqStatus());
		}

		// Note: In QBE the null fields are ignored (Only non-null fields of enquiry are
		// used in the WHERE clause
		// Null fields are simply ignored)

		// “QBE ignores nulls in the probe, but null checks are still required when
		// setting values involves logic, validation, or database calls.”
		Example<Enquiry> example = Example.of(enquiry);

		List<Enquiry> enquiries = enquiryRepo.findAll(example);

		return enquiries.stream().map(enquiryMapper::mapToResponseDto).toList();
	}

	// -------------------------------------------Filter Using
	// JpaSpecificationExecuter------------------------------------

	// “For simple equality filters we can use Query By Example, but in production
	// systems we prefer
	// JPA Specification because it supports dynamic conditions, joins, pagination,
	// and scales better.”

	@Override
	public List<EnquiryResponseDto> getEnquiriesWithFilterUsingSpecification(EnquiryFilterRequestDto filterDto,
			Integer counsellorId) {

		// Step 1: extend the JpaSpecificationExecuter in EnquiryRepository

		// Step 2: Create the separate class (For ex. EnquirySpecification.java) and
		// implements the Specification interface.

		// Step 3: override the toPredicate() method of the Specification interface.

		List<Enquiry> enquiries = enquiryRepo.findAll(new EnquirySpecification(filterDto, counsellorId));

//		enquiryRepo.findAll(EnquirySpecification.filter(filterDto, counsellorId)); 

		return enquiries.stream().map(enquiryMapper::mapToResponseDto).toList();
	}

	@Override
	public EnquiryResponseDto getEnquiryById(Integer enqId) {
		Enquiry enquiry = enquiryRepo.findById(enqId)
				.orElseThrow(() -> new ResourceNotFoundException("Enquiry not found"));

		return enquiryMapper.mapToResponseDto(enquiry);
	}

	@Override
	public EnquiryResponseDto updateEnquiry(EnquiryRequestDto enquiryRequestDto, Integer enquiryId) {

		Enquiry existingEnquiry = enquiryRepo.findById(enquiryId)
				.orElseThrow(() -> new ResourceNotFoundException("Enquiry not found"));

		Counsellor counsellor = counsellorRepo.findById(enquiryRequestDto.getCounsellorId())
				.orElseThrow(() -> new ResourceNotFoundException("Counsellor not found"));

		Course course = courseRepo.findById(enquiryRequestDto.getCourseId())
				.orElseThrow(() -> new ResourceNotFoundException("Course not found"));

		existingEnquiry.setStudentName(enquiryRequestDto.getStudentName());
		existingEnquiry.setStudentPhoneNumber(enquiryRequestDto.getStudentPhoneNumber());
		existingEnquiry.setClassMode(enquiryRequestDto.getClassMode());
		existingEnquiry.setEnquiryStatus(enquiryRequestDto.getEnquiryStatus());
		existingEnquiry.setCounsellor(counsellor);
		existingEnquiry.setCourse(course);

		Enquiry updatedEnquiry = enquiryRepo.save(existingEnquiry);

		return enquiryMapper.mapToResponseDto(updatedEnquiry);
	}
	
	public void deleteEnquiry(Integer enquiryId) {

	    Enquiry enquiry = enquiryRepo
	            .findById(enquiryId)
	            .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found"));

	    enquiryRepo.delete(enquiry);
	}


}
