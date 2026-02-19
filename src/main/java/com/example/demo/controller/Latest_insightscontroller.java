package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Latest_insights;
import com.example.demo.services.Latest_insightsservices;
@RestController
@RequestMapping("/api/v1")
public class Latest_insightscontroller {
	@Autowired
	Latest_insightsservices services8;
	
	@PostMapping("/add8")
	public String add8(@RequestBody Latest_insights n8) {
		return services8.add8(n8);
	}
	@GetMapping("/getall8")
	public List<Latest_insights>getall8(){
		return services8.getall7();
	}
	

}
