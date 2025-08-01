package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.AdminMember;
import com.nit.requestbindingclasses.AdminMemberLoginFormBindingClass;

public interface AdminMemberRepository extends JpaRepository<AdminMember,Integer>{
	
	public AdminMember findByEmail(String email);
	
	public AdminMember findByEmailAndActualPass(String email,String pass);

}
