package fileHandling;

import java.io.File;
import java.io.IOException;

public class CreateFile_Using_File_Class {
	public static void main(String[] args) throws IOException {
//	Creating a new file using File Class.
//	By importing from io package

//	1.Create a folder as fileHandling(FolderName) in 'c' drive. 
//	2.create a file using note pad [Like : Example] and save in fileHandling Folder [like : Example.txt].
//	3.Copy the path and pass to the Constructor of File with in the double quotes Ex : File("C:\\fileHandling\\Example.txt"); 

		File file = new File("C:\\fileHandling");
		System.out.println(file);// C:\fileHandling
		System.out.println(file.toString());// C:\fileHandling
//-------------------------------------------------------------------------------------------------

		File file1 = new File("C:\\fileHandling\\Example.txt");
//						OR	
		File file2 = new File("C:/fileHandling/Example.txt");
		
//  In order to create a new file we have a method createNewFile() and returns boolean.
//	Actual Path "C:\\fileHandling".
//	To Create New File we need to declare filename.extention "C:\\fileHandling\\Example.txt"
//	It throw an CompileTime Exception Called IOException, need to handle it by declaring throws 	
		System.out.println(file1.createNewFile());// true
// File is created again if you re run the code it gives "false". since already created 

//-------------------------------------------------------------------------------------------------		

//	To check the file is created or not we a method exists() and returns boolean
		System.out.println(file1.exists());// true
//-------------------------------------------------------------------------------------------------

// To delete the file we have a method delete() and returns boolean.
		System.out.println(file1.delete());// true
//-------------------------------------------------------------------------------------------------

//	All three Methods Utilization createNewFile(), exists(), delete()
// If file is present delete and again create
		if (file1.exists())
			file1.delete();
		System.out.println(file1.createNewFile());

//------------------------------------------------------------------------------------------------

//	To get Absolute File(Complete Exact File)	
		System.out.println(file1.getAbsolutePath());// C:\fileHandling\Example.txt
//------------------------------------------------------------------------------------------------

//	To get Absolute File(Complete Exact File)	
		System.out.println(file1.getAbsoluteFile());// C:\fileHandling\Example.txt
//------------------------------------------------------------------------------------------------

//	To get File Name	
		System.out.println(file1.getName());// Example.txt
//-----------------------------------------------------------------------------------------------

//	To get path	
		System.out.println(file1.getPath());// C:\fileHandling\Example.txt
//-----------------------------------------------------------------------------------------------

//	Check weather the file is absolute file or not(Complete Exact File or not) 	
		System.out.println(file1.isAbsolute());// true
//-----------------------------------------------------------------------------------------------

// Check weather it a exact file or not 
		System.out.println(file1.isFile());// true
//----------------------------------------------------------------------------------------------

// Check Weather the file is Hidden or not 
		System.out.println(file1.isHidden());// false
//----------------------------------------------------------------------------------------------

// Check Weather the file is Directory or not 
		System.out.println(file1.isDirectory());// false
//----------------------------------------------------------------------------------------------

//	Check weather the file can write or not and returns boolean..
		System.out.println(file1.canWrite());// true

//	you can call SetWritable() Method to Set the value, like file1.setWritable(false) it returns false. 	
		file1.setWritable(false);
		System.out.println(file1.canWrite());// false
//---------------------------------------------------------------------------------------------

//	Check weather the file can read or not and returns boolean.	
		System.out.println(file1.canRead());// true
//---------------------------------------------------------------------------------------------

// Check Weather the file can Execute or not and returns boolean.		
		System.out.println(file1.canExecute());// true
	}
}
