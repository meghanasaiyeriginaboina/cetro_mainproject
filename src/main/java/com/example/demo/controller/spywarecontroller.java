package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.models.spyware;
import com.example.demo.services.spywareservices;
@RestController
@RequestMapping("/api/v1")
public class spywarecontroller {
	@Autowired
	spywareservices service4;
	
	@PostMapping("/add4")
	public String add4(@RequestBody spyware n4) {
		return service4.add4(n4);
	}
	@GetMapping("/getall4")
	public List<spyware>getall4(){
		return service4.getall4();
	}

}
