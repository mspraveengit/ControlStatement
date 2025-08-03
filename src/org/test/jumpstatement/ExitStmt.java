package org.test.jumpstatement;

public class ExitStmt 
{
	public static void main(String[] args) 
	{
		for (int i = 0; i < 10; i++) 
		{
			if (i==5) 
			{
				System.exit(i);
			}
		System.out.println(i);
		}
	System.out.println("Outside the For Loop");
	}
}

