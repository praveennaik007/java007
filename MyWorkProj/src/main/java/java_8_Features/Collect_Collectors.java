package java_8_Features;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Collect_Collectors {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("abc", "ace", "", "bdc", "mkn");
// print Strings by using toList() method	
		List<String> getList = list.stream().collect(Collectors.toList());
		System.out.println(getList);// [abc, ace, , bdc, mkn]
//-------------------------------------------------------------

// print length of the Strings using counting() method		
		Long count = list.stream().collect(Collectors.counting());
		System.out.println(count);// 5

//-------------------------------------------------------------

// print Strings by using toSet() method		
		Set<String> getList1 = list.stream().collect(Collectors.toSet());
		System.out.println(getList1);// [, bdc, mkn, ace, abc]

//-------------------------------------------------------------		

// Print Non-Empty Strings length
		List<String> list1 = Arrays.asList("abc", "ace", "", "bdc", "mkn");

		Long count1 = list1.stream().filter(string -> !string.isEmpty()).collect(Collectors.counting());
		System.out.println(count1);// 4
//--------------------------------------------------------------

//	By using Joining() join non-empty String by " @ ".
		
		List<String> list2 = Arrays.asList("abc", "ace", "", "bdc", "mkn");

		String merge = list2.stream().
				filter(string -> !string.isEmpty()).
				collect(Collectors.joining(" @ "));// abc @ ace @ bdc @ mkn
		System.out.println(merge);

	}

}
