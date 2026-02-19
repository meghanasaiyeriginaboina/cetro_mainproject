package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spying;
import com.example.demo.repository.spyingrepository;
@Service
public class spyingservices {
	@Autowired
	spyingrepository repo6;
	
	public String add6(spying n6) {
		repo6.save(n6);
		return "successfully added";
	}
	public List<spying>getall6(){
		return repo6.findAll();
	}

}
