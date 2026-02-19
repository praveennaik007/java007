package collection_Listproj;

import java.util.LinkedList;

public class LinkedList_Example {
	public static void main(String[] args) {
		LinkedList ll = new LinkedList();
		ll.add(10);
		ll.add(40);
		ll.add(50);
		ll.add(70);
		ll.add(10);
		ll.add(45);

		System.out.println(ll);// [10, 40, 50, 70, 10, 45]
//		ll.addFirst(100);
//		System.out.println(ll);// [100, 10, 40, 50, 70, 10, 45]

//		ll.addLast(500);
//		System.out.println(ll);// [10, 40, 50, 70, 10, 45, 500]

//		ll.remove();
//		System.out.println(ll);// [40, 50, 70, 10, 45]

//		ll.removeFirst();
//		System.out.println(ll);// [40, 50, 70, 10, 45]

//		ll.removeLast();
//		System.out.println(ll);// [10, 40, 50, 70, 10]

//		System.out.println(ll.peek());// 10

//		System.out.println(ll.peekFirst());// 10

//		System.out.println(ll.peekLast());// 45

//		ll.poll();
//		System.out.println(ll);// [40, 50, 70, 10, 45]

//		ll.pollFirst();
//		System.out.println(ll);// [40, 50, 70, 10, 45]

//		ll.pollLast();
//		System.out.println(ll);// [10, 40, 50, 70, 10]

//		System.out.println(ll.element());// 10

		System.out.println(ll.pop());// 10

	}
}
