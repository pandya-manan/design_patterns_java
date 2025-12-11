package adapter;

import java.math.BigDecimal;

public class DemoPaymentProcessor implements PaymentProcessor {

	@Override
	public void pay(BigDecimal amount, CurrencyCode currencyCode) {
		System.out.println("Processing the amount "+amount+currencyCode+" via direct payment method");
		
	}

	
}
