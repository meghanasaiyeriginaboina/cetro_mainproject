package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class spying {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String heading;
	private String subheading;
	private String button1S;
	private String button2S;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getHeading() {
		return heading;
	}
	public void setHeading(String heading) {
		this.heading = heading;
	}
	public String getSubheading() {
		return subheading;
	}
	public void setSubheading(String subheading) {
		this.subheading = subheading;
	}
	public String getButton1S() {
		return button1S;
	}
	public void setButton1S(String button1s) {
		button1S = button1s;
	}
	public String getButton2S() {
		return button2S;
	}
	public void setButton2S(String button2s) {
		button2S = button2s;
	}
	public spying(Integer id, String heading, String subheading, String button1s, String button2s) {
		super();
		this.id = id;
		this.heading = heading;
		this.subheading = subheading;
		button1S = button1s;
		button2S = button2s;
	}
	public spying() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
