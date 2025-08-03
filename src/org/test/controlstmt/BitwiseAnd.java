package org.test.controlstmt;

public class BitwiseAnd 
{
	
	public static void main(String[] args) 
	{
		//Bitwise AND(&)
		int a=10, b=20, c=30, d=40;
		if (a>b & a>c & a>d) 
		{
			System.out.println("A is greatest");
		}
		else if (b>a & b>c & b>d) 
		{
			System.out.println("B is greatest");
		}
		else if (c>d) 
		{
			System.out.println("C is greatest");
		}
		else 
		{
			System.out.println("D is greatest");
		}
	}
}





