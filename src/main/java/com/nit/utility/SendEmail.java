package com.nit.utility;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import com.nit.entity.AdminMember;

@Component
public class SendEmail 
{
	@Autowired
	private JavaMailSender sender;
	@Value("${spring.mail.username}")
	private String from;
	
	public boolean sendMail(String subject, String body,String email)
	{
		try
		{
		   MimeMessage message=sender.createMimeMessage();
		   MimeMessageHelper helper=new MimeMessageHelper(message,true);
		   helper.setTo(email);
		   helper.setFrom(from);
		   helper.setSubject(subject);
		   helper.setText(body,true);
		   sender.send(message);
		   
			return true;
		
	    
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return false;
	
	}
	

}
