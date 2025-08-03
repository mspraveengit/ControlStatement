package org.test.jumpstatement;

public class BreakStmt 
{
	public static void main(String[] args) 
	{
		for (int i = 0; i < 20; i++) 
		{
			if (i==5) 
			{
//				System.out.println(i);
				break;
			}
			System.out.println(i);
		}
	System.out.println("Outside For Loop");
	}
}
