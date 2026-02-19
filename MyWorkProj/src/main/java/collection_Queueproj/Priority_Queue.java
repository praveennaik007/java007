package collection_Queueproj;

import java.util.PriorityQueue;

public class Priority_Queue {
	public static void main(String[] args) {
		PriorityQueue<Integer> p = new PriorityQueue<Integer>();
		p.add(20);
		p.add(15);
		p.add(30);
		p.add(40);
		p.add(10);
		p.add(50);
		p.add(35);
//		System.out.println(p);// [10, 15, 30, 40, 20, 50, 35]

//		p.offer(36);
//		System.out.println(p);// [10, 15, 30, 36, 20, 50, 35, 40]

//		p.remove();
//		System.out.println(p);// [15, 20, 30, 40, 35, 50]

//		p.poll();
//		System.out.println(p);// [15, 20, 30, 40, 35, 50]

//		System.out.println(p.peek());// 10

//		System.out.println(p.element());// 10

	}
}
