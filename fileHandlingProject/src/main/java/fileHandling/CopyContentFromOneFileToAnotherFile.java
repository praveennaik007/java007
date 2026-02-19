package fileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyContentFromOneFileToAnotherFile {
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fin = new FileInputStream("C:/java/fileHandling/Test.txt");
		FileOutputStream fout = new FileOutputStream("C:/java/fileHandling/Task.txt");
// Copied the content from test file to task file.
		int value = 0;
		while ((value = fin.read()) != -1) {
			System.out.print((char) value);
			fout.write(value);
			Thread.sleep(100);
		}
	}
}
