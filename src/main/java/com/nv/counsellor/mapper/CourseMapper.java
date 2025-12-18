package com.nv.counsellor.mapper;

import org.springframework.stereotype.Component;

import com.nv.counsellor.dto.CourseResponseDto;
import com.nv.counsellor.entity.Course;

@Component
public class CourseMapper {
	
	public CourseResponseDto mapToResponseDto(Course course)
	{
		CourseResponseDto courseResponseDto = new CourseResponseDto();
		
		courseResponseDto.setCourseId(course.getCourseId());
		courseResponseDto.setCourseName(course.getCourseName());
		
		return courseResponseDto;
	}
}
