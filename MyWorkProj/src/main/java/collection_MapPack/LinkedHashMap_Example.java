package collection_MapPack;

import java.util.LinkedHashMap;

public class LinkedHashMap_Example {
	public static void main(String[] args) {
		LinkedHashMap<Integer, Integer> link = new LinkedHashMap<Integer, Integer>();
		link.put(10, 1);
		link.put(39, 2);
		link.put(28, 7);
		link.put(48, 3);
		link.put(56, 5);
		link.put(null, 8);
		link.put(37, null);
		link.put(37, null);
		System.out.println(link);// {10=1, 39=2, 28=7, 48=3, 56=5, null=8, 37=null}

	}
}
