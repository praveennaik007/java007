package currency_Pack;

import java.util.Currency;
import java.util.Locale;

public class Get_Indian_Currency {
	public static void main(String[] args) {
//		Locale india = Locale.forLanguageTag("en-IN");
//		Currency currency = Currency.getInstance(india);
//		System.out.println(currency.getCurrencyCode());
//		System.out.println(currency.getSymbol(india));
//		System.out.println(currency.getDisplayName());
		
		Locale india = new Locale("en", "IN");
		Currency currency = Currency.getInstance(india);

		System.out.println("Currency Code: " + currency.getCurrencyCode());
		System.out.println("Currency Symbol: " + currency.getSymbol());
		System.out.println("Currency Name: " + currency.getDisplayName());
	}
}
