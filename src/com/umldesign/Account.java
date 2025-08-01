package com.umldesign;

public class Account {
String accountHolderName;
long accountNumber;
int passWord;
double avilableBalance;

// To creating Constracter
public Account(String accountHolderName, long accountName, int passWord, double avilableBalance) {
	super();
	this.accountHolderName = accountHolderName;
	this.accountNumber = accountName;
	this.passWord = passWord;
	this.avilableBalance = avilableBalance;
}
// account Method
public void accountDetails() {
	System.out.println(accountHolderName);
	System.out.println(accountNumber);
	System.out.println(passWord);
	System.out.println(avilableBalance);
}

}
