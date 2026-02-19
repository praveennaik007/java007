package wrapper_Classes;

public class Coffee_Tea_Main {
	public static void main(String[] args) {
		VendingMachine v = new VendingMachine();
		Coffee x = v.coffeeButton();
		System.out.println(x);
		Tea y = v.teaButton();
		System.out.println(y);
		Milk milk = v.milkButton();
		System.out.println(milk);
	}
}
