package com.rupeshkumar;

public class DebitCardPayment implements IPayment {

	@Override
	public String pay(double amount) {
		return "Payment done through Debit Card.";
	}

}
