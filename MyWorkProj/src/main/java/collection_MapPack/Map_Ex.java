package collection_MapPack;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class Map_Ex {
	public static void main(String[] args) {
		Hashtable<Integer, Integer> ht = new Hashtable<Integer, Integer>();
		ht.put(1, 23);
		ht.put(5, 233);
		ht.put(2, 67);
		ht.put(4, 13);
		ht.put(7, 43);
		ht.put(3, 73);
		ht.put(6, 353);
		ht.put(2, 5);
		ht.put(5, 3);
		ht.put(3, 9);
//		ht.put(null, 353);// NullPointerException
		System.out.println(ht);

		HashMap<Object, Integer> hm = new HashMap<Object, Integer>();
		hm.put("hi", 23);
		hm.put(12, 63);
		hm.put(true, 345);
		hm.put(123.25, 231);
		hm.put(false, 101);
		System.out.println(hm);// {hi=23, false=101, 12=63,
//									123.25=231, true=345}

//	hm.putAll(ht);
//	System.out.println(hm);//{hi=23, 1=23, 2=5, 3=9, 4=13, 
//		false=101, 5=3, 6=353, 7=43, 12=63, 123.25=231, true=345}

//		 hm.remove(12);
//		 System.out.println(hm);//{hi=23, false=101, 123.25=231, true=345}

//	hm.remove(false, 101);
//	System.out.println(hm);//{hi=23, 12=63, 123.25=231, true=345}

//	System.out.println(hm.keySet());//[hi, 12, 123.25, true]

//	System.out.println(hm.values());//[23, 63, 231, 345]
		
//		System.out.println(hm.containsKey(12));// true
		
//		System.out.println(hm.containsValue(101));// true
//
//		Set s = hm.entrySet();
//		for (Object o : s) {
//			System.out.print(o + " ");// hi=23 false=101 12=63 
//									123.25=231 true=345
//		}
//		for (Map.Entry<Object, Integer> i : hm.entrySet()) {
////			System.out.print(i.getKey() + " ");//hi false 12 123.25 true 
////			System.out.print(i.getValue() + " ");// 23 101 63 231 345
//			System.out.print(i + " ");// hi=23 false=101 12=63 123.25=231 true=345
//		}

	}
}
