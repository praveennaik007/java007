package fileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFile_Using_FileOuputStream {
	public static void main(String[] args) throws IOException {
		File file = new File("C:/java007/fileHandlingProject/Task.txt");
		FileOutputStream fout = new FileOutputStream(file);
//	fout.write(65);
//	fout.write(66);
//	fout.write(67);
//	fout.write(68);
//	fout.write(69);
//	fout.write(70);

//		OR
		String s = "HelloWorld";
		for (int i : s.toCharArray()) {
			fout.write((char) i);
		}

//	OR
		
		byte ch[] = { 'P', 'R', 'T', 'A', 'N', 'I' };
		for (byte c : ch) {
			fout.write(c);
		}

		fout.flush();
		fout.close();

	}
}
