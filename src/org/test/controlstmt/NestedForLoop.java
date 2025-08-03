package org.test.controlstmt;

public class NestedForLoop 
{
	public static void main(String[] args) 
	{
		for (int i = 0; i<3; i++) 
		{
			for (int j = 0; j < 4; j++) 
			{
				System.out.println("J value"+j);
			}
			System.out.println("I value"+i);
			System.out.println("\n");
		}
	}
}









