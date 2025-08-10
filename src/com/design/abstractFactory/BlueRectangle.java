package com.design.abstractFactory;

public class BlueRectangle {
	
	public shape createShape() {
		return new Rectangle();
	}
	
	public Color createColor() {
		return new BlueColor();
	}

}
