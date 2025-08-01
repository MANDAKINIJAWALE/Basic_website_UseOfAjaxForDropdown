package com.nit.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.entity.CourseEntity;
import com.nit.entity.EnquiaryStutus;
import com.nit.entity.StudentEnquiry;
import com.nit.requestbindingclasses.StudentEnquiaryFormBindingClass;
import com.nit.requestbindingclasses.StudentEnquiryViewFormBindingClass;
import com.nit.service.StudentEnquiaryService;
import com.nit.utility.DashboardDetails;

@Controller
public class StudentEnquiaryController {
	
	@Autowired
	private StudentEnquiaryService studEnqService;
	
	@PostMapping("/edit")
	public String editFormProcessing(@ModelAttribute StudentEnquiry studEnqEdit,RedirectAttributes rd)
	{
		boolean updateStudentEnq = studEnqService.updateStudentEnq(studEnqEdit);
		if(updateStudentEnq)
		{
			rd.addFlashAttribute("msg", "Student Enquiary Updated Successfully..");
		}
		else
		{
			rd.addFlashAttribute("msg", "Server side error! Student Enquiary Not Updated.");
		}
		return "redirect:edit?id="+studEnqEdit.getId();
	}
	
	@GetMapping("/edit")
	public String editForm(@RequestParam Integer id,Map<String,Object> m )
	{
		commonM(m);
		StudentEnquiry studEnq = studEnqService.findStudentById(id);
		System.out.println(studEnq);
		m.put("studEnqEdit", studEnq);
		
		return "edit_form";
	}
	
	@GetMapping("/ajax")
	public String viewEnqDropDownAjax(@RequestParam String mode , @RequestParam String status,@RequestParam String course,Model model)
	{
		StudentEnquiryViewFormBindingClass  studEnq=new StudentEnquiryViewFormBindingClass();
		studEnq.setClassMode(mode);
		studEnq.setCourse(course);
		studEnq.setEnquiaryStatus(status);
		
		 List<StudentEnquiry> ajaxResult = studEnqService.viewStudentEnqByDropdownAjax(studEnq);
		model.addAttribute("list", ajaxResult);
		
		System.out.println(studEnq);
		return "view_ajax_table";
	}
	
	@GetMapping("/view")
	public String viewEnq(Map<String,Object> map)
	{
		commonM(map);
		List<StudentEnquiry> list = studEnqService.viewStudentsEnq();
		map.put("list", list);
		return "view";
	}
	
	
	@GetMapping("/dashboard")
	public String dashboardPage(Model m) {
		DashboardDetails dashboardData = studEnqService.dashboardData();
		 m.addAttribute("list", dashboardData);
		return "dashboard";
	}
	
	
	@GetMapping("/enquiary")
	public String studentEnquiary(Map<String,Object> map)
	{
		commonM(map);
		map.put("studentEnq", new StudentEnquiaryFormBindingClass());
		return "student_enquiary";
	}
	
	@PostMapping("/enquiary")
	public String studentEnqProcess(@ModelAttribute StudentEnquiaryFormBindingClass studentEnq,RedirectAttributes rd)
	{
		boolean studentEnquiaryAdded = studEnqService.studentEnquiaryAdded(studentEnq);
		if(studentEnquiaryAdded)
		{
			rd.addFlashAttribute("msg", "Student Enquiary added  sucessfully..");
		}
		else
		{
			rd.addFlashAttribute("msg", "Server side error! Please try again..");
		}
		
		return "redirect:/enquiary";
		
	}
	
	
	public void commonM(Map<String,Object> map)
	{
		List<EnquiaryStutus> allEnquiaryStatus = studEnqService.allEnquiaryStatus();
		
		List<String> enqStatus=new ArrayList<>();
		for(EnquiaryStutus es:allEnquiaryStatus)
		{
			enqStatus.add(es.getEnquiaryStatus());
			
		}
		map.put("enqStatus", enqStatus);
		
		List<CourseEntity> courseList = studEnqService.courseList();
		List<String> courses=new ArrayList<>();
		for(CourseEntity ce:courseList)
		{
			courses.add(ce.getCourseName());
		}
		map.put("courses", courses);
		
		
		
	}
	
	
	

}
