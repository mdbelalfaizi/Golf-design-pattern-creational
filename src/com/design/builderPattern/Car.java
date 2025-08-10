package com.design.builderPattern;

public class Car {
	
	private String name;
	private String model;
	private Integer VNo;
	public Car(String name, String model, Integer vNo) {
		super();
		this.name = name;
		this.model = model;
		VNo = vNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public Integer getVNo() {
		return VNo;
	}
	public void setVNo(Integer vNo) {
		VNo = vNo;
	}
	@Override
	public String toString() {
		return "Car [name=" + name + ", model=" + model + ", VNo=" + VNo + "]";
	}
	
	

}
