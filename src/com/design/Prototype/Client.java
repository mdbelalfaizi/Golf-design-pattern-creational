package com.design.Prototype;

public class Client {

	public static void main(String[] args) {
		
		Circle c1=new Circle(12, 20);
		Circle c2=(Circle) c1.copy();
		
		System.out.println(c2);

	}

}
