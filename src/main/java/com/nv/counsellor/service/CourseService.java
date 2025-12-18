package com.nv.counsellor.service;

import java.util.List;
import com.nv.counsellor.dto.CourseResponseDto;


public interface CourseService {
	public List<CourseResponseDto> getAllCourses();
}
