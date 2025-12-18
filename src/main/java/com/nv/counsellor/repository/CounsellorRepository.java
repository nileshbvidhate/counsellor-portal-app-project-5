package com.nv.counsellor.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nv.counsellor.entity.Counsellor;

public interface CounsellorRepository extends JpaRepository<Counsellor, Integer> {

	Boolean existsByEmail(String email);

	Optional<Counsellor> findByEmail(String email);

}
