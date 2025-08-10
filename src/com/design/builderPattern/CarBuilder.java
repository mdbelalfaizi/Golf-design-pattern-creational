package com.design.builderPattern;

public class CarBuilder {
	
	private String name;
	private String model;
	private Integer VNo;
	
	public CarBuilder(String name, String model, Integer vNo) {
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
	
	public Car build() {	
	  Car car=  new Car(this.getName(),this.getModel(),this.getVNo());
	  return car;
		
	}
	

}
