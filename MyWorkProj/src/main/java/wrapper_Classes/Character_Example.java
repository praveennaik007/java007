package wrapper_Classes;

public class Character_Example {
	public static void main(String[] args) {
		char ch = '@';
		Character c = ch;

//	Check weather the given character is digit or not and return boolean
		System.out.println(Character.isDigit(ch));// false

//	Check weather the given character is alphabetic or not and return boolean
		System.out.println(Character.isAlphabetic(ch));// false

//	Check weather the given character is part of javaIdentifier or not and return boolean
		System.out.println(Character.isJavaIdentifierPart(ch));// false

//	Check weather the given character is start with javaIdentifier or not and return boolean
		System.out.println(Character.isJavaIdentifierStart(ch));// false

//	Check weather the given character is Defined or not and return boolean
		int cp = 97;
		System.out.println(Character.isDefined(ch));// true

//		System.out.println(Character.MAX_VALUE);// ?
		
//		System.out.println(Character.MIN_VALUE);//EMPTY

	}
}
