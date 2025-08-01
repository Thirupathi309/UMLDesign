package com.sim;

import java.util.Scanner;

public class SimDriver {
	    public static void main(String[] args) {
	    	  Airtel a = new Airtel("12345l", "4G","Airterl");
	          Idea i = new Idea("67890l", "4G","Idea", "Blue", null);

	          System.out.println("Airtel SIM Details:");
	          a.simDetailes();

	          System.out.println("\nIdea SIM Details:");
	          i.simDetails();
	    }
	}

