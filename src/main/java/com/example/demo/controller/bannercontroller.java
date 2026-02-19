package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.banner;
import com.example.demo.models.navbar;
import com.example.demo.services.bannerservices;
@RestController
@RequestMapping("/api/v1")
public class bannercontroller {
	
	@Autowired
	bannerservices service1;
	 
	 @PostMapping("/add1")
	 public String add1(@RequestBody banner n1) {
		 return service1.add1(n1);
	 }
	 
	 @GetMapping("/getall1")
		public List<banner> getall1(){
			return service1.getall1();

		}
}
