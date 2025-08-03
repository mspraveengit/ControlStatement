package org.test.controlstmt;

public class NestedIF 
{
	public static void main(String[] args) 
	{
		int age=20, empid=500;
		if (age>=20) 
		{
			if (empid>500) 
			{
				System.out.println("Valid Employee ID");
			}
			else 
			{
				System.out.println("Invalid Employee ID");
			}
		}
		else 
		{
			System.out.println("Invalid Age");
		}
	}
}



