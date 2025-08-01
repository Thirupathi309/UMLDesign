package com.umldesign;

public class Idly {
	String color="White";
	String shape;
	String size;
	int price;
	public Idly(String shape, String size, int price) {
		super();
		this.color = color;
		this.shape = shape;
		this.size = size;
		this.price = price;
	}
	
	public void idlyDetails() {
		System.out.println(color);
		System.out.println(shape);
		System.out.println(size);
		System.out.println(price);
	}
	

	

}
