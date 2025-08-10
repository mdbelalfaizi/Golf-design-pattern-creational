package com.design.builderPattern;

public class Driver {

	public static void main(String[] args) {
		
		Car c=new CarBuilder("skoda","Maruti",1987).build();
		
		System.out.println(c);

	}

}
