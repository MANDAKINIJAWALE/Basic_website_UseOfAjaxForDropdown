package com.nit.service;

import javax.servlet.http.HttpSession;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.nit.entity.AdminMember;
import com.nit.repository.AdminMemberRepository;
import com.nit.requestbindingclasses.AdminMemberCreateAccFormBindingClass;
import com.nit.requestbindingclasses.AdminMemberLoginFormBindingClass;
import com.nit.requestbindingclasses.SetPasswordFormBindingClass;

import com.nit.utility.PasswordGenerator;
import com.nit.utility.SendEmail;

@Service
public class AdminMemberServiceImpl implements AdminMemberService {

	@Autowired
	private AdminMemberRepository adminRepo;

	@Autowired
	private SendEmail sendMail;
	
	@Autowired
	private HttpSession session;
	
	
	

	@Override
	public boolean forgetPassword(String email) {
		 AdminMember byEmail = adminRepo.findByEmail(email);
		 
		 if(!ObjectUtils.isEmpty(byEmail))
		 {
			 String password=byEmail.getActualPass();
			 String subject="Forgetted Password";
			 String body="<p>Hi, "+byEmail.getName()+"<br><b>Your password is, "+password+"</b> <br>You can login now with this password</p>";
			 sendMail.sendMail(subject, body, email);
			 return true;
		 }
		 
		
		return false;
	}

	@Override
	public AdminMember getAdminMemberByEmail(String email) {
		return adminRepo.findByEmail(email);
	}

	@Override
	public String login(AdminMemberLoginFormBindingClass loginClass ) {

		AdminMember byEmailAndActualPass = adminRepo.findByEmailAndActualPass(loginClass.getEmail(),loginClass.getPassword());
		if (ObjectUtils.isEmpty(byEmailAndActualPass)) {
			return "Invalid Credential";
		}

		if (!byEmailAndActualPass.getStatus().equals("active")) {
			return "Account not activated! Please set password first...";
		}
		
		
        session.setAttribute("adminId",byEmailAndActualPass.getId());
		return "login successful";
	}

	@Override
	public boolean createAccount(AdminMemberCreateAccFormBindingClass createAcc) {

		// copy object to entity
		AdminMember admin = new AdminMember();
		BeanUtils.copyProperties(createAcc, admin);

		// generate and set andom pass
		String tempPass = PasswordGenerator.getRandomPass();
		admin.setPassword(tempPass);
		admin.setStatus("inactive");

		// save the entity obj
		AdminMember save = adminRepo.save(admin);

		// send mail
		String email = admin.getEmail();
		String baseUrl = "http://localhost:4041/setPass";
		String link = baseUrl + "?email=" + email;

		String subject = "Set Password";

//			String body = "Hi, "+admin.getName() +"<p> your temporary password is, </p>" +tempPass+
//			              "<p>Click the link below to set your password:</p>" +
//			              link ;

		StringBuffer body = new StringBuffer();
		body.append("<h4>Hi, " + admin.getName() + "</h2>");
		body.append("<h4>Your temporary password is, " + tempPass + "</h2>");
		body.append("<h3>Click the link below to set your password</h3>");
		body.append("<a href=\"http://localhost:4041/setPass?email=" + email + "\">Click Here</a>");

		boolean sendMail2 = sendMail.sendMail(subject, body.toString(), email);

		if (sendMail2) {

			return true;
		} else {
			adminRepo.delete(save);
			return false;
		}

	}

	@Override
	public String setPassword(SetPasswordFormBindingClass setPass) {
		AdminMember adminByEmail = adminRepo.findByEmail(setPass.getEmail());

		if (adminByEmail.getPassword() == null) {
			return "You have already changed your password.";
		}

		if (adminByEmail.getPassword().trim().equals(setPass.getTempPassword().trim())) {
			adminByEmail.setActualPass(setPass.getNewPassword());
			adminByEmail.setStatus("active");
			adminByEmail.setPassword(null);
			adminRepo.save(adminByEmail);
			return "Password set sucessfully.You can proceed to login";
		}

		return "Your temporary password is not currect ! Please check again";
	}




}
