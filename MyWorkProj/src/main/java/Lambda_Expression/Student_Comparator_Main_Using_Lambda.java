package Lambda_Expression;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class Student_Comparator_Main_Using_Lambda {
	public static void main(String[] args) {

//		Comparator<Student> c = (o1, o2) -> {
//			if (o1.id > o2.id)
//				return 1;
//			if (o1.id < o2.id)
//				return -1;
//			return 0;
//		};
		Comparator<Student> c = null;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name : ");
		String userName = sc.next();
		if (userName.equalsIgnoreCase("id")) {
			c = (o1, o2) -> {
				if (o1.id > o2.id)
					return 1;
				if (o1.id < o2.id)
					return -1;
				return 0;
			};
		}
		if (userName.equalsIgnoreCase("name")) {
			c = (o1, o2) -> {
				return o1.name.compareTo(o2.name);
			};
		}
		if (userName.equalsIgnoreCase("marks")) {
			c = (o1, o2) -> {
				if (o1.marks > o2.marks)
					return 1;
				if (o1.marks < o2.marks)
					return -1;
				return 0;
			};
		}
		if (userName.equalsIgnoreCase("course")) {
			c = (o1, o2) -> {
				return o1.course.compareTo(o2.course);
			};
		}
		TreeSet<Student> al = new TreeSet<Student>(c);
		al.add(new Student(1, "Abc", 67.8, "cs"));
		al.add(new Student(5, "bbc", 76.8, "is"));
		al.add(new Student(2, "rbc", 87.8, "mca"));
		al.add(new Student(6, "fbc", 89.8, "it"));
		al.add(new Student(8, "cbc", 54.8, "eee"));
		al.add(new Student(7, "ebc", 98.8, "ece"));
		al.add(new Student(4, "dbc", 57.8, "civil"));
		al.add(new Student(3, "mbc", 74.8, "mech"));
		System.out.println(al);
	}
}
