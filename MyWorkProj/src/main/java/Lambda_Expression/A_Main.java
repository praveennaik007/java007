package Lambda_Expression;

public class A_Main {
	public static void main(String[] args) {
//		A a = () -> System.out.println("Hello");
//		a.m1();

//		A a = new A() {
//
//			@Override
//			public void m1(int a, int b) {
//				System.out.println(a + b);
//			}
//
//		};
//		a.m1(10, 20);

		A obj = (a) -> {
			int rev = 0;
			while (a > 0) {
				int d = a % 10;
				rev = rev * 10 + d;
				a /= 10;
			}
			return rev;
		};
		System.out.println(obj.m1(4512));// 30

	}
}
