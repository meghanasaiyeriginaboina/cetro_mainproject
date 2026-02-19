package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.banner;
import com.example.demo.repository.bannerrepository;
@Service
public class bannerservices {
	@Autowired
	bannerrepository repo1;
	public String add1(banner n1) {
		repo1.save(n1);
		return "successfully added";
	}
	public List<banner>getall1(){
		return repo1.findAll();
	}

}
