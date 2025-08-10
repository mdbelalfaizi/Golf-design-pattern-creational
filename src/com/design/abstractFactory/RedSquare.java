package com.design.abstractFactory;

public class RedSquare {
	
	public shape createShape() {
		
		return new Square();
	}

	
	public Color createColor() {
		return new RedColor();
	}
}
