package adapter;

import java.math.BigDecimal;

public class PayPalSDK {
	
	public void sendPayment(BigDecimal amount,CurrencyCode currencyCode)
	{
	
		System.out.println("Processing payment of "+amount+" for the currency code: "+currencyCode+" via PayPal");
	}

}
