package com.tka;

import org.springframework.stereotype.Component;

@Component("sms")
public class SmsNotification implements Notification{

	@Override
	public String notification() {
		
		return "You have received an sms...";
	}

}
