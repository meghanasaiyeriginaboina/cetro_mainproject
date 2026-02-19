package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Latest_insights {
	@Id
	@GeneratedValue()
	private Integer id;
	private String hover1;
	private String hover2;
	private String hover3;
	private String src1;
	private String alt1;
	private String src2;
	private String alt2;
	private String src3;
	private String alt3;
	private String cardtitle1;
	private String card_des1;
	private String cardtitle2;
	private String card_des2;
	private String cardtitle3;
	private String card_des3;
	private String buttonLI;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getHover1() {
		return hover1;
	}
	public void setHover1(String hover1) {
		this.hover1 = hover1;
	}
	public String getHover2() {
		return hover2;
	}
	public void setHover2(String hover2) {
		this.hover2 = hover2;
	}
	public String getHover3() {
		return hover3;
	}
	public void setHover3(String hover3) {
		this.hover3 = hover3;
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
	public String getCardtitle1() {
		return cardtitle1;
	}
	public void setCardtitle1(String cardtitle1) {
		this.cardtitle1 = cardtitle1;
	}
	public String getCard_des1() {
		return card_des1;
	}
	public void setCard_des1(String card_des1) {
		this.card_des1 = card_des1;
	}
	public String getCardtitle2() {
		return cardtitle2;
	}
	public void setCardtitle2(String cardtitle2) {
		this.cardtitle2 = cardtitle2;
	}
	public String getCard_des2() {
		return card_des2;
	}
	public void setCard_des2(String card_des2) {
		this.card_des2 = card_des2;
	}
	public String getCardtitle3() {
		return cardtitle3;
	}
	public void setCardtitle3(String cardtitle3) {
		this.cardtitle3 = cardtitle3;
	}
	public String getCard_des3() {
		return card_des3;
	}
	public void setCard_des3(String card_des3) {
		this.card_des3 = card_des3;
	}
	public String getButtonLI() {
		return buttonLI;
	}
	public void setButtonLI(String buttonLI) {
		this.buttonLI = buttonLI;
	}
	public Latest_insights(Integer id, String hover1, String hover2, String hover3, String src1, String alt1,
			String src2, String alt2, String src3, String alt3, String cardtitle1, String card_des1, String cardtitle2,
			String card_des2, String cardtitle3, String card_des3, String buttonLI) {
		super();
		this.id = id;
		this.hover1 = hover1;
		this.hover2 = hover2;
		this.hover3 = hover3;
		this.src1 = src1;
		this.alt1 = alt1;
		this.src2 = src2;
		this.alt2 = alt2;
		this.src3 = src3;
		this.alt3 = alt3;
		this.cardtitle1 = cardtitle1;
		this.card_des1 = card_des1;
		this.cardtitle2 = cardtitle2;
		this.card_des2 = card_des2;
		this.cardtitle3 = cardtitle3;
		this.card_des3 = card_des3;
		this.buttonLI = buttonLI;
	}
	public Latest_insights() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	

}
