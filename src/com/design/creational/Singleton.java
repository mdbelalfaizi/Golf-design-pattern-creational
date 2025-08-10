package com.design.creational;

public class Singleton {
	
	private static Singleton obj;
	
	private static Singleton getInstance() {
		 if(obj==null) {
			 System.out.println("First Time called");
			 obj= new Singleton();
			 return obj;
		 }
		 else {
			 System.out.println("Except First Time");
			 return obj;
		 }
		
	}

	public static void main(String[] args) {
		
		
		// create insatnce
		
		Singleton s1=Singleton.getInstance();
		Singleton s2=Singleton.getInstance();
		Singleton s3=Singleton.getInstance();
		Singleton s4=Singleton.getInstance();

	}

}
