package com.nv.counsellor.service;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;
import com.nv.counsellor.dto.EnquiryFilterRequestDto;
import com.nv.counsellor.entity.Enquiry;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class EnquirySpecification implements Specification<Enquiry> {

	// It builds a dynamic SQL WHERE condition based on which filters the user has
	// selected.

	// “In Specification, we dynamically build a list of predicates based on
	// available filter values and combine them using AND to generate the final
	// WHERE clause.”

	private static final long serialVersionUID = 4598603093739155137L;
	private EnquiryFilterRequestDto filterDto;
	private Integer counsellorId;

	public EnquirySpecification(EnquiryFilterRequestDto filterDto, Integer counsellorId) {
		this.filterDto = filterDto;
		this.counsellorId = counsellorId;
	}

	// When We implements Specification, we have to provide the definition for the
	// toPredicate method:
	/*
	 * Predicate toPredicate( Root<T> root, CriteriaQuery<?> query, CriteriaBuilder
	 * cb);
	 */
	// Spring Data JPA calls this method behind the scenes. (i.e it is called By
	// Spring data jpa internally no need to call explicitely)

	// where root = Represents the Enquiry table ,Used to access columns
	// query = Represents the SQL query being built
	// cb = CriteriaBuilder comes from EntityManager -> Helper class to create
	// conditions

	@Override
	public @Nullable Predicate toPredicate(Root<Enquiry> root, CriteriaQuery<?> query, CriteriaBuilder cb) {

		List<Predicate> predicatesList = new ArrayList<>();

		// Mandatory filter: counsellor
		predicatesList.add(cb.equal(root.get("counsellor").get("id"), counsellorId));

		// Optional filters

		if (filterDto.getClassMode() != null) {
			predicatesList.add(cb.equal(root.get("classMode"), filterDto.getClassMode()));
		}

		if (filterDto.getCourseId() != null) {
			predicatesList.add(cb.equal(root.get("course").get("id"), filterDto.getCourseId()));
//			This line adds a filter condition to select only those Enquiry records that are associated with a specific Course.
//			equal(left, right) creates a Predicate representing equality (=) in SQL.
//			usage  = cb.equal(root.get("fieldName"), value)
//			It returns a Predicate object, which is what JPA uses to build the SQL WHERE clause.
//			root represents the Enquiry table/entity. "course" is the field in your Enquiry entity:
//			root.get("course") gives you access to the Course entity reference associated with this Enquiry.
//			.get("id") accesses the ID of the course.
		}

		if (filterDto.getEnqStatus() != null) {
			predicatesList.add(cb.equal(root.get("enquiryStatus"), filterDto.getEnqStatus()));
		}

		return cb.and(predicatesList.toArray(new Predicate[0]));

	}

//	Concise way to wite the filter with out using objects and implementing that Specification interface directly in class

////	Preferred in modern Spring Boot projects
//	public static Specification<Enquiry> filter(EnquiryFilterRequestDto filterDto, Integer counsellorId) {
//
//		return (root, query, cb) -> {
//
//			List<Predicate> predicatesList = new ArrayList<>();
//
////			mandatory filter : counsellor
//			predicatesList.add(cb.equal(root.get("counsellor").get("id"), counsellorId));
//			
//			if(filterDto.getClassMode() != null)
//			{
//				predicatesList.add(cb.equal(root.get("classMode"), filterDto.getClassMode()));
//			}
//			
//			if(filterDto.getCourseId() != null)
//			{
//				predicatesList.add(cb.equal(root.get("course").get("id"), filterDto.getCourseId()));
//			}
//			
//			if (filterDto.getEnqStatus() != null) {
//				predicatesList.add(cb.equal(root.get("enquiryStatus"), filterDto.getEnqStatus()));
//			}
//			
//			
//			return cb.and(predicatesList.toArray(new Predicate[0]));
//		};
//
//	}

}
/*
 * “Yes, both implementing Specification directly and returning a Specification
 * via a lambda are valid. Internally Spring Data JPA always calls
 * toPredicate(). The choice depends on code style and complexity.”
 */
