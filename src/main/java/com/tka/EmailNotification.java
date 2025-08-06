package com.tka;

import org.springframework.stereotype.Component;

@Component("email")
public class EmailNotification implements Notification{

	@Override
	public String notification() {
		
		return "You have received an email...";
	}

}
