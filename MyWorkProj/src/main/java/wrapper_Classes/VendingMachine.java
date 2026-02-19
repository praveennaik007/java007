package wrapper_Classes;

class VendingMachine {

	Coffee coffeeButton() {
		return new Coffee();
	}

	Tea teaButton() {
		return new Tea();
	}

	Milk milkButton() {
		return new Milk();
	}
}