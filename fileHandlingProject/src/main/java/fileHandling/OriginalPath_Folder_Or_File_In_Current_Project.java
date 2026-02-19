package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class OriginalPath_Folder_Or_File_In_Current_Project {
	public static void main(String[] args) throws IOException {
// Take current Project path in file
		
//	Create a new file or folder	using createNewFile() method
		File file = new File("C:/java007/fileHandlingProject/Test.txt");
		File file1 = new File("C:/java007/fileHandlingProject/Task.txt");
		System.out.println(file.createNewFile());// true
		System.out.println(file1.createNewFile());// true

	}
}
