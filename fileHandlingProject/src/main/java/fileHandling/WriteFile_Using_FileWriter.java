package fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile_Using_FileWriter {
	public static void main(String[] args) throws IOException {
		File file = new File("C:/java007/fileHandlingProject/Task.txt");
		FileWriter fw = new FileWriter(file);

//		fw.write(65);
//		fw.write(66);
//		fw.write(67);
//		fw.write(68);
//		fw.write(69);
//		fw.write(70);

//			OR
		String s = "Hello";
		for (int i : s.toCharArray()) {
			fw.write((char) i);
		}

//		OR

		byte ch[] = { 'a', 'b', 'T', 'M', 'Y', 'E' };
		for (byte c : ch) {
			fw.write(c);
		}
//			OR

		String str = "This is a java class";
		fw.write(str);

		fw.flush();
		fw.close();

	}
}
