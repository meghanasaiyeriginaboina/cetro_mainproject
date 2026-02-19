package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Help_center {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title1H;
	private String title2H;
	private String description1H;
	private String description2H;
	private String button1H;
	private String button2H;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle1H() {
		return title1H;
	}
	public void setTitle1H(String title1h) {
		title1H = title1h;
	}
	public String getTitle2H() {
		return title2H;
	}
	public void setTitle2H(String title2h) {
		title2H = title2h;
	}
	public String getDescription1H() {
		return description1H;
	}
	public void setDescription1H(String description1h) {
		description1H = description1h;
	}
	public String getDescription2H() {
		return description2H;
	}
	public void setDescription2H(String description2h) {
		description2H = description2h;
	}
	public String getButton1H() {
		return button1H;
	}
	public void setButton1H(String button1h) {
		button1H = button1h;
	}
	public String getButton2H() {
		return button2H;
	}
	public void setButton2H(String button2h) {
		button2H = button2h;
	}
	public Help_center(Integer id, String title1h, String title2h, String description1h, String description2h,
			String button1h, String button2h) {
		super();
		this.id = id;
		title1H = title1h;
		title2H = title2h;
		description1H = description1h;
		description2H = description2h;
		button1H = button1h;
		button2H = button2h;
	}
	public Help_center() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
