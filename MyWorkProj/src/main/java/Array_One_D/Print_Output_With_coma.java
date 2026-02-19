package Array_One_D;

public class Print_Output_With_coma {
	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 6 };
		print(a);
	}

	public static void print(int a[]) {
		for (int i = 0; i < a.length; i++) {
			if (i < a.length - 1) {
				System.out.print(a[i] + ",");
			} else {
				System.out.print(a[i]);
			}
		}
	}

}
