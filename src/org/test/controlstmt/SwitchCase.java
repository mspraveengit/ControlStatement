package org.test.controlstmt;

public class SwitchCase 
{
	public static void main(String[] args) 
	{
		int Weekdays=3;
		
		switch (Weekdays) 
		{
		case 1:
			
			System.out.println("Monday");
			break;
		
		case 2:
			
			System.out.println("Tuesday");
			break;
			
		case 3:
			
			System.out.println("Wednesday");
			break;
 
		default:
			System.out.println("Weekend");
			break;
		}
	}
}




