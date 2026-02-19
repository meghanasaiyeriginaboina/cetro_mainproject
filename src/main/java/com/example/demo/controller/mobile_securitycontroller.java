package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.mobile_security;
import com.example.demo.services.mobile_securityservices;
@RestController
@RequestMapping("/api/v1")
public class mobile_securitycontroller {
	@Autowired
	mobile_securityservices service3;
	
	@PostMapping("/add3")
	public String add3(@RequestBody mobile_security n3) {
		return service3.add3(n3);
	}
	@GetMapping("/getall3")
	public List<mobile_security> getall(){
		return service3.getall3();
	}

}
