package com.delfines.vo;

public class GUser {
	private Integer gUserId;
	private String gEmail;
	
	public GUser(){
		this.gUserId=0;
		this.gEmail="";
	}
	
	public Integer getgUserId() {
		return gUserId;
	}
	public void setgUserId(Integer gUserId) {
		this.gUserId = gUserId;
	}
	public String getgEmail() {
		return gEmail;
	}
	public void setgEmail(String gEmail) {
		this.gEmail = gEmail;
	}
	
}
