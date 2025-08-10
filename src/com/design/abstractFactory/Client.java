package com.design.abstractFactory;

public class Client {

	public static void main(String[] args) {
		
		RedSquare rs=new RedSquare();
		rs.createColor().fill();;
		rs.createShape().draw();
		
		BlueRectangle br=new BlueRectangle();
		br.createColor().fill();
		br.createShape().draw();

	}

}
