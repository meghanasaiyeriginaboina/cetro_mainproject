package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.iPhone;
import com.example.demo.services.iPhoneservices;
@RestController
@RequestMapping("/api/v1")
public class iPhonecontroller {
	@Autowired
	iPhoneservices services_iphones;
	
	@PostMapping("/add_iphones")
	public String add_iphones(@RequestBody iPhone m) {
		return services_iphones.add_iphones(m);
	}
	@GetMapping("/get_iphones")
	public List<iPhone> getIPhones(){
		return services_iphones.getall_iphones();
	}

}
