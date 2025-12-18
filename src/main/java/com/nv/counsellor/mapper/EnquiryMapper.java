package com.nv.counsellor.mapper;

import org.springframework.stereotype.Component;

import com.nv.counsellor.dto.ClassMode;
import com.nv.counsellor.dto.EnquiryRequestDto;
import com.nv.counsellor.dto.EnquiryResponseDto;
import com.nv.counsellor.dto.EnquiryStatus;
import com.nv.counsellor.entity.Counsellor;
import com.nv.counsellor.entity.Course;
import com.nv.counsellor.entity.Enquiry;

@Component
public class EnquiryMapper {
	
	  // Entity -> DTO
    public EnquiryResponseDto mapToResponseDto(Enquiry enquiry) {
       
    	EnquiryResponseDto dto = new EnquiryResponseDto();

    	dto.setEnquiryId(enquiry.getEnqId());
    	dto.setStudentName(enquiry.getStudentName());
    	dto.setStudentPhoneNumber(enquiry.getStudentPhoneNumber());
    	dto.setClassMode(enquiry.getClassMode().name());
    	dto.setEnquiryStatus(enquiry.getEnquiryStatus().name());

    	dto.setCourseId(enquiry.getCourse().getCourseId());
    	dto.setCourseName(enquiry.getCourse().getCourseName()); 

    	dto.setCounsellorId(enquiry.getCounsellor().getCounsellorId());
    	
    	return dto;
    }

    // DTO -> Entity
    public Enquiry mapToEntity(EnquiryRequestDto dto, Counsellor counsellor, Course course) {
        Enquiry enquiry = new Enquiry();

        enquiry.setStudentName(dto.getStudentName());
        enquiry.setStudentPhoneNumber(dto.getStudentPhoneNumber());

        enquiry.setClassMode(dto.getClassMode());
        enquiry.setEnquiryStatus(dto.getEnquiryStatus());

        enquiry.setCounsellor(counsellor);
        enquiry.setCourse(course);

        return enquiry;
    }
    
    public  EnquiryRequestDto mapResponseDtoToRequestDto(EnquiryResponseDto responseDto) {

        EnquiryRequestDto requestDto = new EnquiryRequestDto();

        requestDto.setStudentName(responseDto.getStudentName());
        requestDto.setStudentPhoneNumber(responseDto.getStudentPhoneNumber());

        // Convert String → Enum
        requestDto.setClassMode(
                ClassMode.valueOf(responseDto.getClassMode())
        );

        requestDto.setEnquiryStatus(
                EnquiryStatus.valueOf(responseDto.getEnquiryStatus())
        );

        requestDto.setCourseId(responseDto.getCourseId());
        requestDto.setCounsellorId(responseDto.getCounsellorId());

        return requestDto;
    }
}
