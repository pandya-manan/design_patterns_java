package adapter;

import java.math.BigDecimal;

/*
 *  Target Interface [PaymentProcessor]
 *  Defines the standard interface expected by the client
 */
public interface PaymentProcessor {
	
	void pay(BigDecimal amount,CurrencyCode currencyCode);

}
