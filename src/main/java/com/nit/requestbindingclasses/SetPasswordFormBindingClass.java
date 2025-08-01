package com.nit.requestbindingclasses;

import lombok.Data;

@Data
public class SetPasswordFormBindingClass {
	
	private String email;
	private String tempPassword;
	private String newPassword;
	private String confirmPassword;

}
