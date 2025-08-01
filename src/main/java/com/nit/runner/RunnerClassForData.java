package com.nit.runner;



import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.CourseEntity;
import com.nit.entity.EnquiaryStutus;
import com.nit.repository.CourseEntityRepository;
import com.nit.repository.EnquiaryStatusRepository;


@Component
public class RunnerClassForData implements CommandLineRunner
{
    @Autowired
	private CourseEntityRepository courseRepo;
    
    @Autowired
    private EnquiaryStatusRepository enqRepo;
    
	@Override
	public void run(String... args) throws Exception {
		
		courseRepo.deleteAll();
		enqRepo.deleteAll();
		
		CourseEntity course1=new CourseEntity();
		course1.setCourseName("Java Full Stack");
		CourseEntity course2=new CourseEntity();
		course2.setCourseName("Python Full Stack");
		CourseEntity course3=new CourseEntity();
		course3.setCourseName("Dot Net Full Stack");
		
		EnquiaryStutus status1=new EnquiaryStutus();
		status1.setEnquiaryStatus("New");
		EnquiaryStutus status2=new EnquiaryStutus();
		status2.setEnquiaryStatus("Enrolled");
		EnquiaryStutus status3=new EnquiaryStutus();
		status3.setEnquiaryStatus("Lost");
		
		List<CourseEntity> list1=Arrays.asList(course1,course2,course3);
		List<EnquiaryStutus> list2=Arrays.asList(status1,status2,status3);
		
		courseRepo.saveAll(list1);
		enqRepo.saveAll(list2);
		
		
	}

}
