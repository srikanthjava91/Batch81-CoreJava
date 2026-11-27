package com.languagefundamentals;

public class TestDataTypesDemo1 {

	byte b = 127;
	////CE : Type mismatch: cannot convert from int to byte
///by default, RHS numeric values are int.
///int cannot convert byte, because int is 4 bytes where byte is 1 byte.
///But, Still if we want to store int value into byte, we must need to Type-cast 
/// -128 -127 -126 -125 .....0 1 2 3 4 ...... 127 
	byte b1 = (byte) 257;// explicit type casting

	short s = 32767;
	///CE : Type mismatch: cannot convert from int to short
	short s1 = (short) 32778;

	int i = 2147483647;
	int i1 = (int) 2147483648L;

	/// CE : The literal 2147483648 of type int is out of range 	
//	int i1 = 2147483648;

	long l = 2147483647;// int can convert long : implcit type-casting
	long l1 = 9223372036854775807L;// maximum long value

	/////more than long  9223372036854775807L this value 
///we cannot not store it in long,we must need to choose 
///BigInteger or BigDecimal which are Object Data Types.
///	long l2 = 9223372036854775808L;

	///	By default, RHS decimal point data is double 
	float f = 45.8756546768676F;// F is Mandate
	float f2 = 7556786876565L;// int to float
	float f3 = 9223372036854775808776568.56756587979F;

	/// Type mismatch: cannot convert from double to float	
	float f1 = (float) 45.8756546768676;
	double d = 45.8756546768676D;// D is Optional

	///char range is : 0 to 65535 
	char c = 'A';
	char c1 = 'B';
	///ASCII values can store it in char 
	///A-Z are 65 to 90 
	///a-z are 97 to 122
	char c2 = 88;

	/// UNI-code values 
	char c3 = '\u0040';// Unicode or Hex values
	char c4 = '\u2a2f';
	char c5 = 999;
	
	int i3 = 'A';

	boolean boo = true;
	
	//Type mismatch: cannot convert from int to boolean
//	boolean boo1 = 0;
//	boolean boo2 = 1;
//	
	//Type mismatch: cannot convert from String to boolean
//	boolean boo3 = "true";
//	boolean boo4 = "false";
	
	//False cannot be resolved to a variable
//	boolean boo5 = False;
//	boolean boo6 = True;
	
	//FALSE cannot be resolved to a variable
//	boolean boo7 = FALSE;
//	boolean boo8 = TRUE;
 	
	public static void main(String[] args) {
		System.out.println("main method started ");
		TestDataTypesDemo1 t1 = new TestDataTypesDemo1();

		System.out.println("byte value : " + t1.b);
		System.out.println("byte value : " + t1.b1);

		System.out.println("short value : " + t1.s);

		System.out.println("int value : " + t1.i);
		System.out.println("int value : " + t1.i1);
		System.out.println("int value : " + t1.i3);

		System.out.println("long value : " + t1.l);

		System.out.println("float value : " + t1.f);
		System.out.println("float value : " + t1.f1);
		System.out.println("float value : " + t1.f2);
		System.out.println("float value : " + t1.f3);

		System.out.println("double value : " + t1.d);

		System.out.println("char value : " + t1.c);
		System.out.println("char value : " + t1.c1);
		System.out.println("char value : " + t1.c2);
		System.out.println("char value : " + t1.c3);
		System.out.println("char value : " + t1.c4);
		System.out.println("char value : " + t1.c5);

		System.out.println("boolean value : " + t1.boo);
		
		if(t1.boo) {
			System.out.println("Good Morning ");
			System.out.println("have a nice day !!");
		}

		System.out.println("main method ended ");

	}

}
