package com.design.Prototype;

public class Circle implements prototype {
	
	private int radius;
	private int circumference;
	
	public Circle(Circle c) {
		this(c.getRadius(),c.getCircumference());	
	}

	public Circle(int radius, int circumference) {
		super();
		this.radius = radius;
		this.circumference = circumference;
	}



	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	public int getCircumference() {
		return circumference;
	}

	public void setCircumference(int circumference) {
		this.circumference = circumference;
	}

	@Override
	public prototype copy() {
		return new Circle(this);
	}

	@Override
	public String toString() {
		return "Circle [radius=" + radius + ", circumference=" + circumference + "]";
	}

	
}
