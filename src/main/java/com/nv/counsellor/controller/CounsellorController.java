package com.nv.counsellor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.nv.counsellor.dto.CounsellorRequestDto;
import com.nv.counsellor.dto.CounsellorResponseDto;
import com.nv.counsellor.dto.DashboardResponseDto;
import com.nv.counsellor.dto.LoginRequestDto;
import com.nv.counsellor.service.CounsellorService;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {

	@Autowired
	private CounsellorService counsellorService;

	@GetMapping("/register")
	public String register(Model model) {

		CounsellorRequestDto counsellorRequestDto = new CounsellorRequestDto();

		model.addAttribute("counsellorRequestDto", counsellorRequestDto);

		return "register";// register.html
	}

	@PostMapping("/register")
	public String handleRegister(@ModelAttribute CounsellorRequestDto counsellorRequestDto) {
		counsellorService.register(counsellorRequestDto);

		return "redirect:/login";
	}

	@GetMapping("/login")
	public String login(Model model) {

		LoginRequestDto loginRequestDto = new LoginRequestDto();

		model.addAttribute("loginRequestDto", loginRequestDto);

		return "login";// login.html
	}

	@PostMapping("/login")
	public String handleLogin(@ModelAttribute LoginRequestDto loginRequestDto, HttpSession session, Model model) {

		CounsellorResponseDto counsellorResponseDto = counsellorService.login(loginRequestDto);

//		if (counsellorResponseDto == null) {
//			model.addAttribute("error", "Invalid email or password");
//			return "login";
//		}
//		No need to check null because we handled it at service layer

		session.setMaxInactiveInterval(10 * 60); //If the user does not make any request for 10 minutes,then  session will be invalidated automatically after 10 minutes.

		// Adding counsellor info to session
		session.setAttribute("loggedInCounsellor", counsellorResponseDto);

		return "redirect:/dashboard";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {

		// Invalidate the session to log the user out
		if (session != null) {
			session.invalidate();
		}
		// Redirect to the logout page
//        rerurn "redirect:/"; redirect to the home directly
		return "logout"; // This will render logout.html in templates
	}

	@GetMapping("/dashboard")
	public String getDashboard(HttpSession session, Model model) {

		CounsellorResponseDto loggedInCounsellor = (CounsellorResponseDto) session
				.getAttribute("loggedInCounsellor");

		if (loggedInCounsellor == null) {
			return "redirect:/login";
		}

		DashboardResponseDto dashboardInfo = counsellorService
				.getDashboardInfo(loggedInCounsellor.getCounsellorId());

		model.addAttribute("dashboard", dashboardInfo);
		model.addAttribute("counsellorName", loggedInCounsellor.getName());

		return "dashboard";
	}

}
