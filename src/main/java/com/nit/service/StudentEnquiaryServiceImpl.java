package com.nit.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpSession;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.AdminMember;
import com.nit.entity.CourseEntity;
import com.nit.entity.EnquiaryStutus;
import com.nit.entity.StudentEnquiry;
import com.nit.repository.AdminMemberRepository;
import com.nit.repository.CourseEntityRepository;
import com.nit.repository.EnquiaryStatusRepository;
import com.nit.repository.StudentEnquiryRepository;
import com.nit.requestbindingclasses.StudentEnquiaryFormBindingClass;
import com.nit.requestbindingclasses.StudentEnquiryViewFormBindingClass;
import com.nit.utility.DashboardDetails;

@Service
public class StudentEnquiaryServiceImpl implements StudentEnquiaryService {

	private static final String Integer = null;
	@Autowired
	private CourseEntityRepository courseRepo;
	@Autowired
	private EnquiaryStatusRepository enqRepo;
	@Autowired
	private StudentEnquiryRepository studEnqRepo;
	@Autowired
	private AdminMemberRepository adminRepo;
	@Autowired
	private HttpSession session;
	
	@Override
	public boolean updateStudentEnq(StudentEnquiry stud) {
		Optional<StudentEnquiry> byId = studEnqRepo.findById(stud.getId());
		if(byId.isPresent())
		{
			StudentEnquiry old= byId.get();
			old.setName(stud.getName());
			old.setMobileNo(stud.getMobileNo());
			old.setEnquiaryStatus(stud.getEnquiaryStatus());
			old.setClassMode(stud.getClassMode());
			old.setCourse(stud.getCourse());
			
			studEnqRepo.save(old);
			
			System.out.println(old);
			
			return true;
		}
		return false;
	}
	
	
	@Override
	public StudentEnquiry findStudentById(Integer id) {
		return studEnqRepo.findById(id).get();
	}

	@Override
	public List<StudentEnquiry> viewStudentEnqByDropdownAjax(StudentEnquiryViewFormBindingClass obj) {

		Integer id = (Integer) session.getAttribute("adminId");

		Optional<AdminMember> byId = adminRepo.findById(id);
		if (byId.isPresent()) {

			List<StudentEnquiryViewFormBindingClass> newList = new ArrayList<>();

			AdminMember adminMember = byId.get();
			List<StudentEnquiry> list = adminMember.getStudEnq();

			if (obj.getClassMode() != null && !obj.getClassMode().equals("")) {
				list = list.stream().filter(mode -> mode.getClassMode().equals(obj.getClassMode()))
						.collect(Collectors.toList());
			}
			if (obj.getCourse() != null && !obj.getCourse().equals("")) {
				list = list.stream().filter(course -> course.getCourse().equals(obj.getCourse()))
						.collect(Collectors.toList());
			}
			if (obj.getEnquiaryStatus() != null && !obj.getEnquiaryStatus().equals("")) {
				list = list.stream().filter(status -> status.getEnquiaryStatus().equals(obj.getEnquiaryStatus()))
						.collect(Collectors.toList());
			}

		
			return list;

		}

		return null;
	}

	@Override
	public List<StudentEnquiry> viewStudentsEnq() {

		Integer id = (Integer) session.getAttribute("adminId");
		Optional<AdminMember> op = adminRepo.findById(id);

		if (op.isPresent()) {
			AdminMember adminMember = op.get();
			List<StudentEnquiry> studEnq = adminMember.getStudEnq();
			
            return studEnq;

		}

		return null;
	}

	@Override
	public DashboardDetails dashboardData() {

		Integer id = (Integer) session.getAttribute("adminId");
		System.out.println(id);
		Optional<AdminMember> op = adminRepo.findById(id);

		if (op.isPresent()) {
			AdminMember adminMember = op.get();
			List<StudentEnquiry> studEnq = adminMember.getStudEnq();

			int totalStudEnqCount = studEnq.size();

			List<StudentEnquiry> enrolledEnqList = studEnq.stream()
					.filter(str -> str.getEnquiaryStatus().equals("Enrolled")).collect(Collectors.toList());
			int enrolledStudEnqCount = enrolledEnqList.size();

			int lostStudEnqCount = studEnq.stream().filter(str -> str.getEnquiaryStatus().equals("Lost"))
					.collect(Collectors.toList()).size();

			DashboardDetails dashboard = new DashboardDetails();
			dashboard.setTotalEnq(totalStudEnqCount);
			dashboard.setEnrolledEnq(enrolledStudEnqCount);
			dashboard.setLostEnq(lostStudEnqCount);

			return dashboard;
		}

		return null;
	}

	@Override
	public boolean studentEnquiaryAdded(StudentEnquiaryFormBindingClass studentEnq) {

		StudentEnquiry enq = new StudentEnquiry();
		// studentEnq.setEnquiaryStatus("New");

		BeanUtils.copyProperties(studentEnq, enq);
		enq.setEnquiaryStartDate(LocalDate.now());

		Integer id = (Integer) session.getAttribute("adminId");
		enq.setAdminMember(adminRepo.findById(id).get());

		StudentEnquiry save = studEnqRepo.save(enq);

		return true;
	}

	@Override
	public List<CourseEntity> courseList() {
		return courseRepo.findAll();
	}

	@Override
	public List<EnquiaryStutus> allEnquiaryStatus() {
		return enqRepo.findAll();
	}

}
