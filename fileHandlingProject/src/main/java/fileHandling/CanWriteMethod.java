package fileHandling;

import java.io.File;

public class CanWriteMethod {
	public static void main(String[] args) {

		File file1 = new File("C:\\fileHandling\\Example.txt");

//	Go to FileName.txt(Example.txt) file -> Right Click -> properties [select read only]
//	Check the file can be writable or not. It returns false. 
//	Because the file is in [read only mode]. So we cannot write.
		System.out.println(file1.canWrite());// false

// By using Below Method, we can change from [read only] to [writable].
		file1.setWritable(true);
		System.out.println(file1.canWrite());// true
//	It returns true.
// You can cross check
// [Go to FileName.txt(Example.txt) file -> Right Click -> properties],
// It is "un-selected" the check box [read only].

//	By using Below Method again we can make read only
		file1.setReadOnly();
		System.out.println(file1.canRead());
// You can cross check -> [Go to FileName.txt(Example.txt) file -> Right Click -> properties],
// It selected the [read only box].

	}
}
