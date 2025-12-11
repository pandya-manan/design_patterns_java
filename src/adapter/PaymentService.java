package adapter;

import java.math.BigDecimal;

/*
 * Payment Service will be done as a client to use the payment processor
 */
public class PaymentService {
	
	public void processPayment(PaymentProcessor paymentProcessor,BigDecimal amount,CurrencyCode currencyCode)
	{
		paymentProcessor.pay(amount,currencyCode);
	}

}
