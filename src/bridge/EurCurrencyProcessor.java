package bridge;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class EurCurrencyProcessor implements CurrencyProcessor{

	@Override
	public void pay(BigDecimal amount) {
		// TODO Auto-generated method stub
		NumberFormat f=NumberFormat.getCurrencyInstance(Locale.GERMANY);
		System.out.println("EUR Payment of "+f.format(amount));
		
	}

}
