package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class spyware {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title3;
	private String feature1;
	private String f1_description;
	private String src1;
	private String alt1;
	private String feature2;
	private String f2_description;
	private String src2;
	private String alt2;
	private String feature3;
	private String f3_description;
	private String src3;
	private String alt3;
	private String feature4;
	private String f4_description;
	private String src4;
	private String alt4;
	private String feature5;
	private String f5_description;
	private String src5;
	private String alt5;
	private String feature6;
	private String f6_description;
	private String src6;
	private String alt6;
	private String button1_sp;
	private String button2_sp;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle3() {
		return title3;
	}
	public void setTitle3(String title3) {
		this.title3 = title3;
	}
	public String getFeature1() {
		return feature1;
	}
	public void setFeature1(String feature1) {
		this.feature1 = feature1;
	}
	public String getF1_description() {
		return f1_description;
	}
	public void setF1_description(String f1_description) {
		this.f1_description = f1_description;
	}
	public String getSrc1() {
		return src1;
	}
	public void setSrc1(String src1) {
		this.src1 = src1;
	}
	public String getAlt1() {
		return alt1;
	}
	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}
	public String getFeature2() {
		return feature2;
	}
	public void setFeature2(String feature2) {
		this.feature2 = feature2;
	}
	public String getF2_description() {
		return f2_description;
	}
	public void setF2_description(String f2_description) {
		this.f2_description = f2_description;
	}
	public String getSrc2() {
		return src2;
	}
	public void setSrc2(String src2) {
		this.src2 = src2;
	}
	public String getAlt2() {
		return alt2;
	}
	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}
	public String getFeature3() {
		return feature3;
	}
	public void setFeature3(String feature3) {
		this.feature3 = feature3;
	}
	public String getF3_description() {
		return f3_description;
	}
	public void setF3_description(String f3_description) {
		this.f3_description = f3_description;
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
	public String getFeature4() {
		return feature4;
	}
	public void setFeature4(String feature4) {
		this.feature4 = feature4;
	}
	public String getF4_description() {
		return f4_description;
	}
	public void setF4_description(String f4_description) {
		this.f4_description = f4_description;
	}
	public String getSrc4() {
		return src4;
	}
	public void setSrc4(String src4) {
		this.src4 = src4;
	}
	public String getAlt4() {
		return alt4;
	}
	public void setAlt4(String alt4) {
		this.alt4 = alt4;
	}
	public String getFeature5() {
		return feature5;
	}
	public void setFeature5(String feature5) {
		this.feature5 = feature5;
	}
	public String getF5_description() {
		return f5_description;
	}
	public void setF5_description(String f5_description) {
		this.f5_description = f5_description;
	}
	public String getSrc5() {
		return src5;
	}
	public void setSrc5(String src5) {
		this.src5 = src5;
	}
	public String getAlt5() {
		return alt5;
	}
	public void setAlt5(String alt5) {
		this.alt5 = alt5;
	}
	public String getFeature6() {
		return feature6;
	}
	public void setFeature6(String feature6) {
		this.feature6 = feature6;
	}
	public String getF6_description() {
		return f6_description;
	}
	public void setF6_description(String f6_description) {
		this.f6_description = f6_description;
	}
	public String getSrc6() {
		return src6;
	}
	public void setSrc6(String src6) {
		this.src6 = src6;
	}
	public String getAlt6() {
		return alt6;
	}
	public void setAlt6(String alt6) {
		this.alt6 = alt6;
	}
	public String getButton1_sp() {
		return button1_sp;
	}
	public void setButton1_sp(String button1_sp) {
		this.button1_sp = button1_sp;
	}
	public String getButton2_sp() {
		return button2_sp;
	}
	public void setButton2_sp(String button2_sp) {
		this.button2_sp = button2_sp;
	}
	public spyware(Integer id, String title3, String feature1, String f1_description, String src1, String alt1,
			String feature2, String f2_description, String src2, String alt2, String feature3, String f3_description,
			String src3, String alt3, String feature4, String f4_description, String src4, String alt4, String feature5,
			String f5_description, String src5, String alt5, String feature6, String f6_description, String src6,
			String alt6, String button1_sp, String button2_sp) {
		super();
		this.id = id;
		this.title3 = title3;
		this.feature1 = feature1;
		this.f1_description = f1_description;
		this.src1 = src1;
		this.alt1 = alt1;
		this.feature2 = feature2;
		this.f2_description = f2_description;
		this.src2 = src2;
		this.alt2 = alt2;
		this.feature3 = feature3;
		this.f3_description = f3_description;
		this.src3 = src3;
		this.alt3 = alt3;
		this.feature4 = feature4;
		this.f4_description = f4_description;
		this.src4 = src4;
		this.alt4 = alt4;
		this.feature5 = feature5;
		this.f5_description = f5_description;
		this.src5 = src5;
		this.alt5 = alt5;
		this.feature6 = feature6;
		this.f6_description = f6_description;
		this.src6 = src6;
		this.alt6 = alt6;
		this.button1_sp = button1_sp;
		this.button2_sp = button2_sp;
	}
	public spyware() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	

}
