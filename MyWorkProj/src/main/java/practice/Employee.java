package practice;
import java.util.*;

public class Employee {
	int id;
	String name;
	double sal;

	public Employee(String name, double sal) {
		this.id = this.hashCode();
		this.name = name;
		this.sal = sal;
	}

	@Override
	public String toString() {
		return this.id + " " + this.name + " " + this.sal;
	}

	public static void main(String[] args) {
		Employee e1 = new Employee("praveen", 75000);
		Employee e2 = new Employee("kumar", 45000);
		Employee e3 = new Employee("naik", 40000);
		Employee e4 = new Employee("vasanth", 80000);
		Employee e5 = new Employee("venkataramana", 100000);

		Comparator com = new Comparator()

		{
			@Override
			public int compare(Object obj1, Object obj2) {
				Employee e1 = (Employee) obj1;
				Employee e2 = (Employee) obj2;
				return ((Integer) e1.id).compareTo(e2.id);
			}
		};
		TreeSet ts = new TreeSet(com);
		ts.add(e1);
		ts.add(e2);
		ts.add(e3);
		ts.add(e4);
		ts.add(e5);

		Iterator itr = ts.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
