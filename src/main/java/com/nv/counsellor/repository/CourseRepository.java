package com.nv.counsellor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nv.counsellor.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

}
