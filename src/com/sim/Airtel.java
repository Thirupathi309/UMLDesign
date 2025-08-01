package com.sim;

public class Airtel extends Sim {
	String color;


    public Airtel(String simNo, String networkType, String color) {
        super(simNo, networkType, "Airtel");
        this.color = color;
    
	}
	// Method
	public void simDetailes() {
		System.out.println(simNo);
		System.out.println(networkType);
		System.out.println(serviceProvider);
		System.out.println(color);
	// By using super key word
	//	super.simDetailes();
		  System.out.println("Color: " + color);
	}

}
