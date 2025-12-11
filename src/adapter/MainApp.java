package adapter;

import java.math.BigDecimal;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PaymentService paymentService=new PaymentService();
		PaymentProcessor demo = new DemoPaymentProcessor();
		paymentService.processPayment(demo, new BigDecimal(25000),CurrencyCode.GBP);
		
		System.out.println();
		demo=new PayPalAdapter(new PayPalSDK());
		paymentService.processPayment(demo, new BigDecimal(50000),CurrencyCode.SGD);
	}

}
