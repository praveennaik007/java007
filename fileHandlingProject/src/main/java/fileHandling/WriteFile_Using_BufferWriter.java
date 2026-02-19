package fileHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile_Using_BufferWriter {
	public static void main(String[] args) throws IOException {
		File file = new File("C:/java007/fileHandlingProject/Task.txt");

		BufferedWriter bw = new BufferedWriter(new FileWriter(file));
		String s = "Byee";
		bw.write(s);

		bw.flush();
		bw.close();

	}
}
