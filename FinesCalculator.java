package com.codegnan.controlstatements;

import java.util.Scanner;

public class FinesCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("enter code :");
		int code=sc.nextInt();
		System.out.println("Enter days :");
		int days=sc.nextInt();
		int fine=0;
		switch (code) {
		case 1 :
			if(days>0 && days<6) {
				fine=days*1;
				System.out.println(fine);
			}else {
				System.out.println("invalid code");
			}
			break;
		case 2 :
			if( days>5 && days<11) {
				fine=(5*1)+(days-5)*2;
				System.out.println(fine);
			}else {
				System.out.println("invalid code");
			}break;
		case 3:
			if(days>10) {
			fine=(5*1)+(5*2)+(days-10)*5;
			System.out.println(fine);
		}else {
			System.out.println("invalid code");
		}
		
			
		

	}

	}}
/*Q1)Problem Statement:
A library system calculates fines based on days overdue:
•	Code 1: 1–5 days → $1/day
•	Code 2: 6–10 days → $2/day
•	Code 3: >10 days → $5/day
The user inputs a code and days overdue, and the program outputs the total fine or "Invalid Code".

Input Format:
Two integers: code and days, separated by a space.

Output Format:
An integer (total fine) or the string "Invalid Code

Example
•	Input: 1 3
•	Output: 3

Constraints:
•	1 ≤ code ≤ 3
•	1 ≤ days ≤ 30
•	Use a switch statement*/