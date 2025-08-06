package com.tka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class User {

	@Qualifier("email")
	@Autowired
	private Notification email;
	
	@Qualifier("sms")
	@Autowired
	private Notification sms;
	
	
	@Override
	public String toString() {
		return "User [email=" + email + ", sms=" + sms + "]";
	}
	public Notification getEmail() {
		return email;
	}
	public void setEmail(Notification email) {
		this.email = email;
	}
	public Notification getSms() {
		return sms;
	}
	public void setSms(Notification sms) {
		this.sms = sms;
	}
	
}
