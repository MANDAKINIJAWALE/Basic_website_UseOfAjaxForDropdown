package com.nit.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "Admin_Member")
@NoArgsConstructor
@AllArgsConstructor
public class AdminMember {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String email;
	private Long mobileNo;
	//temporary pass
	private String password;
	private String actualPass;
	private String status;
	@OneToMany(mappedBy = "adminMember",cascade = CascadeType.ALL  )
	private List<StudentEnquiry> studEnq;
	
	

}
