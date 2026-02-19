package fileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile_Using_FileReader {
	public static void main(String[] args) throws IOException {
// Take current Project path in file	
		
		File file = new File("C:/java007/fileHandlingProject/Test.txt");

//	Read File Using FileReader

		FileReader fr = new FileReader(file);
		int read = 0;
		while ((read = fr.read()) != -1) {
			System.out.print((char) read);
		}

//		OR

		FileReader fr1 = new FileReader(file);

		int read1 = 0;
		String s = "";
		while ((read1 = fr1.read()) != -1) {
			s += (char) read1;
		}
		System.out.println(s);
		fr.close();
		fr1.close();

// We don't have readLine() method in FileReader
	}
}
