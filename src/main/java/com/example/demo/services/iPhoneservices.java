package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.iPhone;
import com.example.demo.repository.iPhonerepository;
@Service
public class iPhoneservices {
	@Autowired
	iPhonerepository repo_iphone;
	
	public String add_iphones(iPhone m) {
		repo_iphone.save(m);
		return "successfully added";
	}
	public List<iPhone>getall_iphones(){
		return repo_iphone.findAll();
	}
	

}
