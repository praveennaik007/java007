package collection_MapPack;

import java.util.TreeMap;

public class TreeMap_Example {
	public static void main(String[] args) {
		TreeMap<Integer, String> tm = new TreeMap<Integer, String>();
		tm.put(2, "hi");
		tm.put(5, "byee");
		tm.put(3, "hello");
		tm.put(1, "sai");
		tm.put(7, "chaii");
		tm.put(4, "biscuit");
		tm.put(6, "coffee");
		tm.put(9, "greentea");
		System.out.println(tm);
		System.out.println(tm.descendingMap());
	}
}
