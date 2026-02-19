package fileHandling;

import java.io.File;
import java.io.IOException;

public class RelativePathExample {
	public static void main(String[] args) throws IOException {

		File file1 = new File("C:\\fileHandling\\Example.txt");
//							OR
		File file2 = new File("C:/fileHandling/Example.txt");

//	NO NEED TO COPY COMPLETE PATH BUT JUST BY DECLARING(./)
//	IN CASE IN OUR PROJECT IF WE HAVE ANY FILE, WE CAN RELATIVE PATH.
//	FOR SUPPOUSE, I NEED THE FILE IN MY CURRENT PROJECT.
//	LET SAY (Example.txt). I WANT TO MY CURRENT PROJECT
//	IF I WANT Example.txt FILE WE NEED TO USE ("C:/fileHandling/Example.txt") 
//	INSTED OF (C:/fileHandling/)THIS WE CAN USE ("./Example.txt")
//	(./) will refer to the current directory 

		File file3 = new File("./Example.txt");
		if (file3.exists())
			file3.delete();
		System.out.println(file3.createNewFile());
		System.out.println(file3.getName());// Example.txt

	}
}
