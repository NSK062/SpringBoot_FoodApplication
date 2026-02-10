package com.cg.BiteBeeFoodApplication.loginCredentials;

public class UserLogin {
	private String userEmail;
	private String userpassword;
	
	
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserpassword() {
		return userpassword;
	}
	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}
	@Override
	public String toString() {
		return "UserLogin [userEmail=" + userEmail + ", userpassword=" + userpassword + "]";
	}
	

}
