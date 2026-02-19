package fileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadFile_Using_BufferedReader {
	public static void main(String[] args) throws IOException {
// Take current Project path in file

		File file = new File("C:/java007/fileHandlingProject/Test.txt");
// By Using FileReader Reading Buffered Reader

		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
// By using read() method
		System.out.println(br.read());// 72
		int read = 0;
		while ((read = br.read()) != -1) {
			System.out.print((char) read);
		}

//-------------------------------------------------------------		

//	By Using readLine() method
		String readLine = "";
		while ((readLine = br.readLine()) != null) {
			System.out.print(readLine);
		}

//-------------------------------------------------------------		

// By Using readLine() method Another Way

		System.out.println(br.readLine());// Hi To Everyone

//		To read line by line We have a method called readLine() and returns String
		String value = "";
		String readLine1 = "";
		while ((readLine1 = br.readLine()) != null) {
			value += readLine1 + "\n";
		}
		System.out.println(value);

//-------------------------------------------------------------
//		Another Way
//	By using FileInputStream reading BufferedReader

		FileInputStream fis = new FileInputStream(file);
		InputStreamReader isr = new InputStreamReader(fis);
		BufferedReader br1 = new BufferedReader(isr);
		String s = "";
		String value1 = "";
		while ((value1 = br1.readLine()) != null) {
			s += value1 + "\n";
		}
		System.out.println(s);

		br1.close();
		br.close();

	}
}
