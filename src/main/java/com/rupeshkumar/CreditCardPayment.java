package com.rupeshkumar;

public class CreditCardPayment implements IPayment {

	@Override
	public String pay(double amount) {
		return "Payment done through Credit Card.";
	}

}
