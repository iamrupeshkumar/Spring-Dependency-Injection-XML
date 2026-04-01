package com.rupeshkumar;

public class UpiPayment implements IPayment {

	@Override
	public String pay(double amount) {
		return "Payment done through UPI.";
	}

}
