package encapsulation;

public class Student_Login_Main {
	public static void main(String[] args) {
		Student_Login s = new Student_Login("raj", "raj@123");
		System.out.println(s.getUn());// raj
		System.out.println(s.getPwd());// raj@123

		System.out.println(s.login("raj", "raj@123"));// true

	}
}
