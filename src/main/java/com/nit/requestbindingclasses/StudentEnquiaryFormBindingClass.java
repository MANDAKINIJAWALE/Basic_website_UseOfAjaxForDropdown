package com.nit.requestbindingclasses;

import java.time.LocalDate;

import lombok.Data;

@Data
public class StudentEnquiaryFormBindingClass {
	
	private String name;
	private Long mobileNo;
	private String classMode;
	private String course;
	private String enquiaryStatus;
	private LocalDate enquiaryStartDate;

}
