package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Latest_insights;
import com.example.demo.repository.Latest_insightsrepository;
@Service
public class Latest_insightsservices {
	@Autowired
	Latest_insightsrepository repo7;
	
	public String add8(Latest_insights n7) {
		repo7.save(n7);
		return "successfully added";
				
	}
	public List<Latest_insights>getall7(){
		return repo7.findAll();
	}
}
