package com.nit.service;

import javax.servlet.http.HttpSession;

import com.nit.entity.AdminMember;
import com.nit.requestbindingclasses.AdminMemberCreateAccFormBindingClass;
import com.nit.requestbindingclasses.AdminMemberLoginFormBindingClass;
import com.nit.requestbindingclasses.SetPasswordFormBindingClass;


public interface AdminMemberService {
	
	public String login(AdminMemberLoginFormBindingClass loginClass);
	public boolean createAccount(AdminMemberCreateAccFormBindingClass createAcc);
	public String setPassword(SetPasswordFormBindingClass setpass);
	public boolean forgetPassword(String email);
	public AdminMember getAdminMemberByEmail(String email);
	
	

}
