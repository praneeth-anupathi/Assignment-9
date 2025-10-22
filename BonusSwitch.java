package com.codegnan.controlstatements;

import java.util.Scanner;

public class BonusSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int code = sc.nextInt();
		int salary = sc.nextInt();
		int bonus=0;
		switch(code) {
		case 1:
		bonus=salary*1/10;
		System.out.println(bonus);
			break;
		case 2:
			bonus=salary*1/20;
			break;
		case 3:
			bonus=500;
			System.out.println(bonus);
			break;
		default:
			System.out.println("invallid Role");
		}
		
	}

}
/*
A company awards bonuses based on employee role:
•	Role Code 1 (Manager): 10% of salary
•	Role Code 2 (Developer): 5% of salary
•	Role Code 3 (Intern): $500 flat bonus
The user inputs a role code and salary, and the program outputs the bonus amount or "Invalid Role".

Input Format:
Two integers: code and salary, separated by a space.

Output Format:
An integer (bonus amount) or the string "Invalid Role".

Example:
•	Input: 1 50000
•	Output: 5000

Constraints:
•	1 ≤ code ≤ 3
•	1000 ≤ salary ≤ 100000
•	Use a switch statement*/