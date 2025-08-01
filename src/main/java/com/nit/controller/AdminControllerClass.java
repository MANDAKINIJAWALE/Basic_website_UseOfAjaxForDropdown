package com.nit.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.entity.AdminMember;
import com.nit.requestbindingclasses.AdminMemberCreateAccFormBindingClass;
import com.nit.requestbindingclasses.AdminMemberLoginFormBindingClass;
import com.nit.requestbindingclasses.SetPasswordFormBindingClass;
import com.nit.service.AdminMemberService;

@Controller
public class AdminControllerClass {

	@Autowired
	private AdminMemberService adminSer;
	
	@Autowired
	private HttpSession session;
	
	@GetMapping("/logout")
	public String logOut()
	{
		session.invalidate();
		return "home";
	}
	
	@GetMapping("/forget")
	public String forgetPass() {
		return "recoverPass";
	}
	
	@PostMapping("/forget")
	public String forgetPassProc(@RequestParam String email,RedirectAttributes rd)
	{
		boolean forgetPassword = adminSer.forgetPassword(email);
		if(forgetPassword)
		{
			rd.addFlashAttribute("msg", "Password Send to your mail! Please check your mail...");
		}
		else
		{
			rd.addFlashAttribute("msg", "You are entering wrong email please check...");
		}

		return "redirect:/forget";
	}
	

	@GetMapping("/login")
	public String loginPage(Model m) {
		m.addAttribute("loginObj", new AdminMemberLoginFormBindingClass());
		return "login";
	}

	@PostMapping("/login")
	public String loginPageProc(@ModelAttribute AdminMemberLoginFormBindingClass loginObj, RedirectAttributes rd) {
		 System.out.println(loginObj);
		String loginMsg = adminSer.login(loginObj);
		
		if(loginMsg.contains("success"))
		{
			return "redirect:dashboard";
		}
		
		rd.addFlashAttribute("msg", loginMsg);
		
        return "redirect:login";
			 
	}

	@GetMapping("/signIn")
	public String signInPage(Model model) {
		// If data was not passed from redirect (adminMember not present) → create a new
		// blank form.
		// If data was passed via flash attributes (from POST) → preserve it.

		if (!model.containsAttribute("adminMember")) {
			model.addAttribute("adminMember", new AdminMemberCreateAccFormBindingClass());
		}

		return "register";
	}

	@PostMapping("/signIn")
	public String signInProceed(@ModelAttribute AdminMemberCreateAccFormBindingClass adminMember, RedirectAttributes rd,
			Model m) {
		AdminMember byEmail = adminSer.getAdminMemberByEmail(adminMember.getEmail());

		if (ObjectUtils.isEmpty(byEmail)) {
			boolean account = adminSer.createAccount(adminMember);
			if (account) {
				rd.addFlashAttribute("succ", "Please check the mail! mail send with temporary password...");
				rd.addFlashAttribute("adminMember", adminMember);

			} else {
				rd.addFlashAttribute("msg", "Server side error or weak internet connection ! Plase try again...");
			}
		} else {
			rd.addFlashAttribute("msg",
					"This address is already linked to an existing account. To continue Please Log In...");
		}

		return "redirect:signIn";
	}

	

	/*
	 * th:value="${email}" uses the value from model attribute email. If you use
	 * th:field="*{email}", it's expected to come from the form backing object.
	 */

	@GetMapping("/setPass")
	public String setPassword(@RequestParam String email, Model model) {
		model.addAttribute("email", email);

		SetPasswordFormBindingClass set = new SetPasswordFormBindingClass();
		set.setEmail(email);
		model.addAttribute("setPassObj", set);
		return "set_password";
	}

	@PostMapping("/setPass")
	public String setPasswordPro(@ModelAttribute SetPasswordFormBindingClass setPassObj, RedirectAttributes rd) {

		if (setPassObj.getNewPassword().trim().equals(setPassObj.getConfirmPassword().trim())) {
				 String setPassword = adminSer.setPassword(setPassObj);
				 
				 rd.addFlashAttribute("succ", setPassword);
		} else {
				rd.addFlashAttribute("msg", "Your new password and confirm password are not matching ! Please try again");
			}
		
		return "redirect:setPass?email=" + setPassObj.getEmail();

	}

	

}
