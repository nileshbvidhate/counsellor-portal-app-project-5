package com.nv.counsellor.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.nv.counsellor.dto.ClassMode;
import com.nv.counsellor.dto.EnquiryStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Enquiry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer enqId;

	private String studentName;
	private String studentPhoneNumber;
	
	
	@Enumerated
	private ClassMode classMode;
	
	@Enumerated
	private EnquiryStatus enquiryStatus;

	@ManyToOne
	@JoinColumn (name = "course_id")
	private Course course;

	@ManyToOne
	@JoinColumn(name = "counsellor_id")
	private Counsellor counsellor;

	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;
}

