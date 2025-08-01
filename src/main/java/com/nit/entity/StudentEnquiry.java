package com.nit.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="Student_Enquiary")
@NoArgsConstructor
@AllArgsConstructor
public class StudentEnquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private Long mobileNo;
	private String classMode;
	private String course;
	private String enquiaryStatus="New";
	private LocalDate enquiaryStartDate;
	private LocalDate enquiaryEndDate;
	@ManyToOne
	@JoinColumn(name="admin_id")
	private AdminMember adminMember;
	

}
