package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Help_center;
import com.example.demo.services.Help_centerservices;

@RestController
@RequestMapping("/api/v1")
public class Help_centercontroller {
	@Autowired
	Help_centerservices service5;
	
	@PostMapping("/add5")
	public String add5(@RequestBody Help_center n5) {
		return service5.add5(n5);
	}
	@GetMapping("/getall5")
	public List<Help_center>getall5(){
		return service5.getall5();
	}
	

}
