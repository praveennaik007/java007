package fileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadFile_Using_Scanner {
	public static void main(String[] args) throws IOException {
// Take current Project path in file
		
		File file = new File("C:/java007/fileHandlingProject/Test.txt");

		Scanner sc = new Scanner(file);
// To read file we have a method called hasNext() and next() method for each word
// To print Token by Token or Word by Word
//				while (sc.hasNext()) {
//					System.out.println(sc.next());// It Prints Token by Token or Word by Word
//				}

//	To print Line by Line
// To read file we have a method called hasNextLine() and nextLine() method for each Line
// and returns boolean.
		while (sc.hasNextLine()) {
			System.out.println(sc.nextLine());// It Prints Line by Line
		}
		sc.close();

	}
}
