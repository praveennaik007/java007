package fileHandling;

import java.io.File;

public class IsHiddenMethod {
	public static void main(String[] args) {

		File file1 = new File("C:\\fileHandling\\Example.txt");
		
//	Go to Example.txt file -> Right Click -> properties [select hidden]
//	Check the file is hidden or not. It returns true.
		System.out.println(file1.isHidden());// true
		
//	Again go back [Go to Example.txt file -> Right Click -> properties [un-select hidden].
		System.out.println(file1.isHidden());// false

	}
}
