package com.nv.counsellor.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.nv.counsellor.entity.Enquiry;

public interface EnquiryRepository extends JpaRepository<Enquiry, Integer>, JpaSpecificationExecutor<Enquiry> {

	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);

}
