package com.nv.counsellor.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nv.counsellor.dto.CourseResponseDto;
import com.nv.counsellor.entity.Course;
import com.nv.counsellor.mapper.CourseMapper;
import com.nv.counsellor.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepository courseRepo;
	
	@Autowired
	private CourseMapper courseMapper;
	
	@Override
	public List<CourseResponseDto> getAllCourses() {
		
		List<Course> courses = courseRepo.findAll();
		
		
//		return courses.stream()
//				.map(course -> courseMapper.mapToResponseDto(course))
//				.toList();
		
		return courses.stream()
				.map(courseMapper::mapToResponseDto)
				.toList();
	}

}
