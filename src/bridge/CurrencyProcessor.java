package bridge;

import java.math.BigDecimal;

/*
 * Defines the interface to implement various types of payments
 */
public interface CurrencyProcessor {
	
	void pay(BigDecimal amount);

}
