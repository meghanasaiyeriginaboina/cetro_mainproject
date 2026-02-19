package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Help_center;
import com.example.demo.repository.Help_centerrepository;
@Service
public class Help_centerservices {
	@Autowired
	Help_centerrepository repo5;
	
	public String add5(Help_center n5) {
		repo5.save(n5);
		return "successfully added";
	}
	public List<Help_center>getall5(){
		return repo5.findAll();
	}

}
