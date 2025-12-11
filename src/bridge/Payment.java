package bridge;

import java.math.BigDecimal;

public abstract class Payment {

	/*
	 * This is the bridge to the underlying implementation
	 * 
	 */
	protected CurrencyProcessor currencyProcessor;
	
	public Payment(CurrencyProcessor currencyProcessor)
	{
		this.currencyProcessor=currencyProcessor;
	}
	public abstract void pay(BigDecimal amount);
}
