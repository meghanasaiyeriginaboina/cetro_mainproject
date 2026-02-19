package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.mobile_security;
import com.example.demo.repository.mobile_securityrepository;
@Service
public class mobile_securityservices {
	@Autowired
	mobile_securityrepository repo3;
	public String add3(mobile_security n3) {
		repo3.save(n3);
		return "successfully added";
	}
	public List<mobile_security> getall3(){
		return repo3.findAll();
	}

}
