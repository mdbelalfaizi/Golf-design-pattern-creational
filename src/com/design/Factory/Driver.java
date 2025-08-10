package com.design.Factory;

public class Driver {

	public static void main(String[] args) {
		
		Notification notification;
		
		notification=new SMSNotification();
		notification.notification();
		
		notification=new EmailNotication();
		notification.notification();
		
		

	}

}
