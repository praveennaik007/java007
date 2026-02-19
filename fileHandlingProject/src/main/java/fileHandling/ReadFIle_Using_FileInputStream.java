package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadFIle_Using_FileInputStream {
// Take current Project path in file
	
	public static void main(String[] args) throws IOException {
		File file = new File("C:/java007/fileHandlingProject/Test.txt");

//	Read File Using FileInputStream	

		FileInputStream fin = new FileInputStream(file);

		int read = 0;
		while ((read = fin.read()) != -1) {
			System.out.print((char) read);
		}

//		OR

		FileInputStream fin1 = new FileInputStream(file);
		int read1 = 0;
		String s = "";
		while ((read1 = fin1.read()) != -1) {
			s += (char) read1;
		}
		System.out.println(s);
		fin.close();
		fin1.close();

// We don't have readLine() method in FileInputStream

	}
}
