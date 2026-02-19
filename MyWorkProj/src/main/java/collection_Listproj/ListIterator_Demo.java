package collection_Listproj;

import java.util.*;

public class ListIterator_Demo {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("Apple");
		al.add("Bananna");
		al.add("Custured Apple");
		al.add("Mango");
		al.add("Grapes");

//		ListIterator<String> itr1 = al.listIterator();
//		while (itr1.hasNext()) {
//			System.out.print(itr1.nextIndex() + " ");
//			System.out.print(itr1.next());// 0 Apple1 Bananna2 Custured Apple3 Mango4 Grapes
//
//		}

//		ListIterator<String> itr2 = al.listIterator(al.size());
//		while (itr2.hasPrevious()) {
//			System.out.print(itr2.previousIndex() + " ");
//			System.out.print(itr2.previous());// 4 Grapes3 Mango2 Custured Apple1 Bananna0 Apple
//		}

		ListIterator<String> itr = al.listIterator();
		while (itr.hasNext()) {
			Object o = itr.next();
			if (itr.nextIndex() == 1) {
				itr.add("Pine Apple");
			}
		}
		itr.set("Orange");
		System.out.println(al);// [Apple, Pine Apple, Bananna, Custured Apple, Mango, Orange]

	}
}
