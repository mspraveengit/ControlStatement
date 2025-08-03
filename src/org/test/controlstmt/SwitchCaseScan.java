package org.test.controlstmt;

import java.util.Scanner;

public class SwitchCaseScan 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter the Weekday");
		Scanner s = new Scanner(System.in);
		int weekday = s.nextInt();
		switch (weekday) 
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
