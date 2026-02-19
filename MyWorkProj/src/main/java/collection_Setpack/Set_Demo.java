package collection_Setpack;

import java.util.HashSet;

public class Set_Demo {
	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		hs.add(null);
		hs.add(50);
		hs.add(10);
		hs.add(null);
		System.out.println(hs);// [null, 50, 20, 40, 10, 30]

	}
}
