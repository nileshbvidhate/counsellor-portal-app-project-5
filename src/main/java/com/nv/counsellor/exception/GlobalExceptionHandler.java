package com.nv.counsellor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	public String handleDuplicateEmail(DuplicateEmailException e, Model model) {

        model.addAttribute("status", HttpStatus.CONFLICT.value()); // 409
        model.addAttribute("error", "Duplicate Email");
        model.addAttribute("message", e.getMessage());

        return "error/409"; // Thymeleaf page
    }
	
	@ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFound(ResourceNotFoundException e, Model model) {

        model.addAttribute("status", HttpStatus.NOT_FOUND.value()); // 404
        model.addAttribute("error", "Resource Not Found");
        model.addAttribute("message", e.getMessage());

        return "error/404";
    }
	
	@ExceptionHandler(BadCredentialsException.class)
    public String handleBadCredentials(BadCredentialsException e, Model model) {

        model.addAttribute("status", HttpStatus.UNAUTHORIZED.value()); // 401
        model.addAttribute("error", "Unauthorized");
        model.addAttribute("message", e.getMessage());

        return "error/401";
    }

    @ExceptionHandler(BadRequestException.class)
    public String handleBadRequest(BadRequestException e, Model model) {

        model.addAttribute("errorMessage", e.getMessage());
        return "error/400"; 
    }
	
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model)
    {
    	model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value()); //500
    	model.addAttribute("error","Internal Server Error");
    	model.addAttribute("message", "Something went wrong... Please try again later");
    	
    	return "error/500";
    }
	
}
