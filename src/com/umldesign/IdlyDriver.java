package com.umldesign;
import java.util.*;
public class IdlyDriver {

	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter the shape of idly");
	String shape=scanner.nextLine();
	System.out.println("Enter the size of the Idly");
	String size=scanner.next();
	System.out.println("Enter the price of the idly");
	int price=scanner.nextInt();
	
	Idly i=new Idly(shape, size,price);
	     i.idlyDetails();
	    
	}

}
