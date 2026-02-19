package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class mobile_security {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String src3;
	private String alt3;
	private String title2;
	private String description2;
	private String button1_ms;
	private String button2_ms;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSrc3() {
		return src3;
	}
	public void setSrc3(String src3) {
		this.src3 = src3;
	}
	public String getAlt3() {
		return alt3;
	}
	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}
	public String getTitle2() {
		return title2;
	}
	public void setTitle2(String title2) {
		this.title2 = title2;
	}
	public String getDescription2() {
		return description2;
	}
	public void setDescription2(String description2) {
		this.description2 = description2;
	}
	public String getButton1_ms() {
		return button1_ms;
	}
	public void setButton1_ms(String button1_ms) {
		this.button1_ms = button1_ms;
	}
	public String getButton2_ms() {
		return button2_ms;
	}
	public void setButton2_ms(String button2_ms) {
		this.button2_ms = button2_ms;
	}
	public mobile_security(Integer id, String src3, String alt3, String title2, String description2, String button1_ms,
			String button2_ms) {
		super();
		this.id = id;
		this.src3 = src3;
		this.alt3 = alt3;
		this.title2 = title2;
		this.description2 = description2;
		this.button1_ms = button1_ms;
		this.button2_ms = button2_ms;
	}
	public mobile_security() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
