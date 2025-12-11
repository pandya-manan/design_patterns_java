package adapter;

import java.math.BigDecimal;

public class PayPalAdapter implements PaymentProcessor{

	private PayPalSDK payPal;
	public PayPalAdapter(PayPalSDK payPalSDK) {
		this.payPal=payPalSDK;
	}
	@Override
	public void pay(BigDecimal amount, CurrencyCode currencyCode) {
		System.out.println("Processing the amount "+amount+currencyCode+" via PayPal");
		
	}
	

}
