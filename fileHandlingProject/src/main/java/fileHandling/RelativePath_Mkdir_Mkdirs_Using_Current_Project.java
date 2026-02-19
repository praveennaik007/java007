package fileHandling;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class RelativePath_Mkdir_Mkdirs_Using_Current_Project {
	public static void main(String[] args) throws IOException {
// Take Current Project Path
		File file = new File("C:/java007/fileHandlingProject");

// To create one folder :
//	create the folder by using mkdir() method 
//	It creates folder at the last of the path 

		File file3 = new File("./program");
		System.out.println(file3);// .\program
		System.out.println(file3.mkdir());// true
// To check : Right click on project ->click on Refresh
//	check in your project the is visible
//		OR
//	To check :
//	Right Click on the Current Project ->properties ->
//	Location :Point cursor on the Box[Show in System Explorer] click on it.
//	Open the particular folder and check you will get the created folder

//-------------------------------------------------------------------------------------------------------		

// To create multiple folders
// create the folder by using mkdirs() method 
// It creates folder at the last of the path 
		File file4 = new File("./program1/program2/program3/program4");
		System.out.println(file4.mkdirs());
// To check : Right click on project ->click on Refresh
//	check in your project the is visible
//		OR
//	To check :
//	Right Click on the Current Project ->properties ->
//	Location :Point cursor on the Box[Show in System Explorer] click on it.
//	Open the particular folder and check you will get the created folder
//	In a directory i want to print all the files(in java all files and folders are file only)
//------------------------------------------------------------------------------------------------------

//		
		File file5 = new File("C:/fileHandling");
		System.out.println(file5.list());// [Ljava.lang.String;@4aa8f0b4

		System.out.println(Arrays.toString(file5.list()));// [Example.txt]

//-----------------------------------------------------------------------------------------------------		

// Take the File path as current Project
// To print file list
		File file6 = new File("C:/java007/fileHandlingProject");
		System.out.println(file6.list());// [Ljava.lang.String;@7960847b

		for (String string : file6.list()) {
			System.out.print(string + " ");// .classpath .project .settings pom.xml 
//											program program1 src target Task.txt Test.txt 

		}
//		OR
		System.out.println(Arrays.toString(file6.list()));// [.classpath, .project, .settings, pom.xml, 
//															program, program1, src, target, Task.txt, Test.txt]

//-----------------------------------------------------------------------------------------------------
//		To print all the list of files with absolute path by using listFiles();
		System.out.println(Arrays.toString(file6.listFiles()));// [C:\java007\fileHandlingProject\.classpath, 
//																C:\java007\fileHandlingProject\.project,
//																C:\java007\fileHandlingProject\.settings,
//																C:\java007\fileHandlingProject\pom.xml,	
//																C:\java007\fileHandlingProject\program, 
//																C:\java007\fileHandlingProject\program1, 
//																C:\java007\fileHandlingProject\src,
//																C:\java007\fileHandlingProject\target, 
//																C:\java007\fileHandlingProject\Task.txt, 
//																C:\java007\fileHandlingProject\Test.txt]


	}
}
