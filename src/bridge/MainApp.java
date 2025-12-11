package bridge;

import java.math.BigDecimal;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//The client decides which abstraction to pair with which implementation
		
		//Combination 1: A net banking payment (abstraction) in EUR implementation
		Payment eurPayment=new NetBankingPayment(new EurCurrencyProcessor());
		eurPayment.pay(new BigDecimal("200.50"));
		
		Payment usdPayment=new CreditCardPayment(new UsdCurrencyProcessor());
		usdPayment.pay(new BigDecimal("450.50"));
	}

}
