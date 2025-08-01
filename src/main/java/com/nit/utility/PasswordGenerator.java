package com.nit.utility;

import org.apache.commons.lang3.RandomStringUtils;

public class PasswordGenerator {

	public static String getRandomPass() {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		String pwd = RandomStringUtils.random(7, characters);
		return pwd;
	}

}
