package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.spying;
import com.example.demo.services.spyingservices;

@RestController
@RequestMapping("/api/v1")
public class spyingcontroller {
	@Autowired
	spyingservices service6;
	
	@PostMapping("/add6")
	public String add6(@RequestBody spying n6) {
		return service6.add6(n6);
	}
	@GetMapping("/getall6")
	public List<spying>getall6(){
		return service6.getall6();
	}
	

}
