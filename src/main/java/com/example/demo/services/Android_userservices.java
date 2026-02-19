package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Android_user;
import com.example.demo.repository.Android_userrepository;
@Service
public class Android_userservices {
	@Autowired
	Android_userrepository repo2;
	public String add2(Android_user n2) {
		repo2.save(n2);
		return "Successfully added";
	}
	public List<Android_user>getall2(){
		return repo2.findAll();
	}

}
