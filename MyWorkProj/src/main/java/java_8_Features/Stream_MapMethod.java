package java_8_Features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Stream_MapMethod {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Raj", "ram", "Rajesh");
//		list.stream().map(n -> n * n).forEach(n -> System.out.println(n));//25
//		list.stream().map(String::valueOf).forEach(System.out::println);//5
		list.stream().map(n -> n.length()).forEach(System.out::print);// 336
	}
}
