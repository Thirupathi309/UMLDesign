package com.sim;

public class Idea extends Sim {
String color;
private char[] simDetails;
//String simDetailes;


public Idea(String simNo, String networkType, String serviceProvider, String color, String simDetailes) {
	super(simNo, networkType, serviceProvider);
	this.color = color;
	this.color = simDetailes;
}
public void simDetails() {
	System.out.println(simNo);
	System.out.println(networkType);
	System.out.println(serviceProvider);
	System.out.println(color);
	System.out.println(simDetails);
	
	// By Using super keyword
	// super.simDetails;
	  
}	
}
