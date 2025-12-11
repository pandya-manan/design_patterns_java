package bridge;

import java.math.BigDecimal;

public class CreditCardPayment extends Payment{
	
	public CreditCardPayment(CurrencyProcessor currencyProcessor) {
		super(currencyProcessor);
		
	}
	
	private void connectToCreditCardTerminal()
	{
		System.out.println("[CreditCardTerminal] connection is being established...");
		try
		{
			Thread.sleep(1500);
		}
		catch(InterruptedException e)
		{
			throw new RuntimeException(e);
		}
		System.out.println("[CreditCardTerminal] connection is successful");
	}

	@Override
	public void pay(BigDecimal amount) {
		// TODO Auto-generated method stub
		System.out.println("-------------BEGIN CREDIT CARD TERMINAL TRANSACTION-----------");
		connectToCreditCardTerminal();
		currencyProcessor.pay(amount);
		System.out.println("-------------END CREDIT CARD TERMINAL TRANSACTION--------------");
		
	}

}
