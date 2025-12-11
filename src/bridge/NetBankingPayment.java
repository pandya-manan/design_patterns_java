package bridge;

import java.math.BigDecimal;

/*
 * A refined abstraction for handling net banking payments
 */
public class NetBankingPayment extends Payment{
	
	public NetBankingPayment(CurrencyProcessor currencyProcessor)
	{
		super(currencyProcessor);
	}
	
	/*
	 * A sample helper method to show how to connect to banking api.In real world, it will call the exact api exposed by the particular bank
	 */
	private void connectToBankingApi()
	{
		System.out.println("[NetBankingPayment] establishing secure connection to Bank API");
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			throw new RuntimeException(e);
		}
		System.out.println("[NetBanking] connection successful");
	}

	@Override
	public void pay(BigDecimal amount) {
		// TODO Auto-generated method stub
		System.out.println("--------------BEGIN NET BANKING TRANSACTION--------------");
		connectToBankingApi();
		currencyProcessor.pay(amount);
		System.out.println("--------------END NET BANKING TRANSACTION-----------------");
	}
	
	

}
