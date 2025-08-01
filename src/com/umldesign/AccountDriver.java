package com.umldesign;
import java.util.*;
public class AccountDriver {
	public static void main(String[] args) {
		/* We can used Scanner method or Class Method
		 * 
		 */
//		Scanner scanner=new Scanner(System.in);
//		System.out.println("Enter the account holder name");
//		String accountHolder=scanner.next();
//		System.out.println("Enter the account number");
//		String accountNumber=scanner.next();
//		System.out.println("enter the password");
//		int password=scanner.nextInt();
//		System.out.println("Enter the balance");
//		double balance=scanner.nextDouble();
//	
		
		Account a=new Account("Kathi",741852963,9128,7000);
		        a.accountDetails();
		 System.out.println("======================");
		
		
		Account a1=new Account("Lavanya",963852741l, 1998, 5000);
		        a1.accountDetails();
		   System.out.println("============================");
		   
	    Account a2=new Account("Likhitha", 9182603378l,1998,6000);
	            a2.accountDetails();
		        
		
	}

}
