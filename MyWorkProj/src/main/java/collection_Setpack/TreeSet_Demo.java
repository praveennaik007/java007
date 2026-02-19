package collection_Setpack;

import java.util.TreeSet;

public class TreeSet_Demo {
	public static void main(String[] args) {
		TreeSet ts = new TreeSet();
		ts.add(5);
		ts.add(3);
		ts.add(10);
		ts.add(6);
		ts.add(7);
		ts.add(2);
//		ts.add(null);// NullPointerException
//		ts.add("hi");// ClassCastException
		System.out.println(ts);// [2, 3, 5, 6, 7, 10]

		System.out.println(ts.descendingSet());// [10, 7, 6, 5, 3, 2]
	}
}
