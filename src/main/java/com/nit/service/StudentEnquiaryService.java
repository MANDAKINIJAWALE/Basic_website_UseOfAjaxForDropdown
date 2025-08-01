package com.nit.service;

import java.util.List;

import com.nit.entity.CourseEntity;
import com.nit.entity.EnquiaryStutus;
import com.nit.entity.StudentEnquiry;
import com.nit.requestbindingclasses.StudentEnquiaryFormBindingClass;
import com.nit.requestbindingclasses.StudentEnquiryViewFormBindingClass;
import com.nit.utility.DashboardDetails;

public interface StudentEnquiaryService {
	
	public boolean studentEnquiaryAdded(StudentEnquiaryFormBindingClass studentEnq );
	public List<StudentEnquiry> viewStudentsEnq();
	public List<CourseEntity> courseList();
	public List<EnquiaryStutus> allEnquiaryStatus();
    public DashboardDetails dashboardData();
    public List<StudentEnquiry> viewStudentEnqByDropdownAjax(StudentEnquiryViewFormBindingClass obj);
    
    public StudentEnquiry findStudentById(Integer id);
    
    public boolean updateStudentEnq(StudentEnquiry stud);
	
}
