package com.nv.counsellor.controller;

import com.nv.counsellor.dto.EnquiryRequestDto;
import com.nv.counsellor.dto.EnquiryResponseDto;
import com.nv.counsellor.mapper.EnquiryMapper;
import com.nv.counsellor.dto.CounsellorResponseDto;
import com.nv.counsellor.dto.CourseResponseDto;
import com.nv.counsellor.dto.EnquiryFilterRequestDto;
import com.nv.counsellor.service.CourseService;
import com.nv.counsellor.service.EnquiryService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/enquiry")
public class EnquiryController {

	@Autowired
	private EnquiryService enquiryService;

	@Autowired
	private CourseService courseService;

	@Autowired
	private EnquiryMapper enquiryMapper;

	/**
	 * Display the Add Enquiry form
	 */
	@GetMapping("/add")
	public String showAddEnquiryForm(Model model, HttpSession session) {

		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		model.addAttribute("enquiryRequest", new EnquiryRequestDto());
		model.addAttribute("courses", courseService.getAllCourses());

		return "enquiry/add";
	}

	/**
	 * Handle Add Enquiry form submission
	 */
	@PostMapping("/add")
	public String addEnquiry(@Valid @ModelAttribute("enquiryRequest") EnquiryRequestDto enquiryRequest, BindingResult bindingResult,
			Model model, HttpSession session) {
		
		if (bindingResult.hasErrors()) {
	        return "enquiry/add";
	    }
		
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		enquiryRequest.setCounsellorId(loggedInCounsellor.getCounsellorId());

		if (bindingResult.hasErrors()) {
			model.addAttribute("courses", courseService.getAllCourses());
			return "enquiry/add";
		}

		enquiryService.insertEnquiry(enquiryRequest);

		session.setAttribute("successMessage", "Enquiry added successfully");

		return "redirect:/enquiry/list";
	}

	/**
	 * LIST PAGE – shows all enquiries in table (no actions)
	 * so that when we add the enquiry it will redirect to this enquiry list.
	 */ 
	@GetMapping("/list")
	public String showEnquiryList(Model model, HttpSession session) {

		// Get logged-in counsellor from session
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		List<EnquiryResponseDto> enquiries = enquiryService.getEnquiriesByCounsellorId(loggedInCounsellor.getCounsellorId());

		model.addAttribute("enquiries", enquiries);

		return "enquiry/list";
	}

	/**
	 * VIEW PAGE – single enquiry with update/delete options
	 */
	@GetMapping("/view/{enquiryId}")
	public String viewEnquiry(@PathVariable Integer enquiryId, Model model, HttpSession session) {

		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		EnquiryResponseDto enquiry = enquiryService.getEnquiryById(enquiryId);

		model.addAttribute("enquiry", enquiry);

		return "enquiry/view";
	}

	/**
	 * View & Filter Enquiries
	 */
	@GetMapping("/view-enquiries")
	public String viewEnquiries(EnquiryFilterRequestDto filterDto, HttpSession session, Model model) {

		// Get logged-in counsellor from session
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}
		
//		-----------------------------Dynamic filter using Query By Example --------------------------------
//		List<EnquiryResponseDto> enquiries = enquiryService.getEnquiriesWithFilterUsingQBE(filterDto,
//				loggedInCounsellor.getCounsellorId());
		
//		----------------------------Dynamic filter using JpaSpecificationExecuter--------------------------
		List<EnquiryResponseDto> enquiries = enquiryService.getEnquiriesWithFilterUsingSpecification(filterDto,
				loggedInCounsellor.getCounsellorId());

		List<CourseResponseDto> courses = courseService.getAllCourses();

		model.addAttribute("enquiries", enquiries);
		model.addAttribute("courses", courses);
		model.addAttribute("filterDto", filterDto);

		return "enquiry/view-enquiries";
	}

	@GetMapping("/update/{enquiryId}")
	public String showUpdateEnquiryPage(@PathVariable Integer enquiryId, HttpSession session, Model model) {

		// Get logged-in counsellor from session
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		EnquiryResponseDto enquiryResponseDto = enquiryService.getEnquiryById(enquiryId);

		EnquiryRequestDto enquiryRequestDto = enquiryMapper.mapResponseDtoToRequestDto(enquiryResponseDto);

		model.addAttribute("enquiryRequest", enquiryRequestDto);
		model.addAttribute("enquiryId", enquiryId);
		model.addAttribute("courses", courseService.getAllCourses());

		return "enquiry/update";
	}

	@PostMapping("/update/{enquiryId}")
	public String handleUpdateEnquiry(@Valid @ModelAttribute EnquiryRequestDto dto, @PathVariable Integer enquiryId,
			BindingResult result, HttpSession session, Model model) {

		// Get logged-in counsellor from session
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		if (result.hasErrors()) {
			model.addAttribute("courses", courseService.getAllCourses());
			model.addAttribute("enquiryId", enquiryId);
			return "enquiry/edit-enquiry";
		}

		dto.setCounsellorId(loggedInCounsellor.getCounsellorId());

		enquiryService.updateEnquiry(dto, enquiryId);

		return "redirect:/enquiry/view-enquiries";
	}

	// Show delete confirmation page
	@GetMapping("/delete/{enquiryId}")
	public String showDeletePage(@PathVariable Integer enquiryId, HttpSession session, Model model) {

		// Get logged-in counsellor
		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		// Fetch enquiry details
		EnquiryResponseDto enquiry = enquiryService.getEnquiryById(enquiryId);

		model.addAttribute("enquiry", enquiry);
		return "enquiry/delete";
	}

	// Handle deletion
	@PostMapping("/delete/{enquiryId}")
	public String deleteEnquiry(@PathVariable Integer enquiryId, HttpSession session) {

		CounsellorResponseDto counsellor = (CounsellorResponseDto) session.getAttribute("loggedInCounsellor");

		if (counsellor == null) {
			return "redirect:/login";
		}

		// Delete the enquiry
		enquiryService.deleteEnquiry(enquiryId);

		return "redirect:/enquiry/view-enquiries";
	}

}
