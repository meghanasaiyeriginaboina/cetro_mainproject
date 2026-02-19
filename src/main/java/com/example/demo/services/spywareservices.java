package com.example.demo.services;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spyware;
import com.example.demo.repository.spywarerepository;
@Service
public class spywareservices {
	@Autowired
	spywarerepository repo4;
	public String add4(spyware n4) {
		repo4.save(n4);
		return "successfully added";
	}
	public List<spyware>getall4(){
		return repo4.findAll();
	}

}
