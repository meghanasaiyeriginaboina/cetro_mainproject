package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Android_user;
import com.example.demo.services.Android_userservices;
@RestController
@RequestMapping("/api/v1")
public class Android_usercontroller {
	@Autowired
	Android_userservices service2;
	
	@PostMapping("/add2")
	public String add2(@RequestBody Android_user n2) {
		return service2.add2(n2);
	}
	
	@GetMapping("/getall2")
	public List<Android_user> getall2() {
		return service2.getall2();
	}
	

}
