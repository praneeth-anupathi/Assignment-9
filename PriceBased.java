package com.codegnan.controlstatements;

import java.util.Scanner;

public class PriceBased {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		int room = sc.nextInt();
		int season = sc.nextInt();
		int price =0 ;
		switch (room) {
		case 1:
			if(season==1) {
				price=100;
				System.out.println("$ "+price);
			}else if(season==2){
				price=80;
				System.out.println("$ "+price);
			}else {
				System.out.println("Invalid input");

			}
			break;
		case 2:
			if(season==1) {
				price=200;
				System.out.println("$ "+price);
			}else if(season==2) {
				price=150;
				System.out.println("$ "+price);
			}else {
				System.out.println("Invalid input");

			}
			break;
			default:
				System.out.println("Invalid input");
		}

	}

}
/*A hotel system prices rooms based on type and season:
•	Room Types:
o	1: Standard
o	2: Deluxe
•	Seasons:
o	1: Peak
o	2: Off-Peak
•	Prices:
o	Standard Room:
	Peak → $100

	Off-Peak → $80


o	Deluxe Room:
	Peak → $200

	Off-Peak → $150

Input Format:
Two integers: room and season, separated by a space.
Output Format:
One of:
"$100", "$80", "$200", "$150", or "Invalid Input"

Example:
•	Input: 1 1
•	Output: $100

Constraints:
•	1 ≤ room ≤ 2
•	1 ≤ season ≤ 2
•	Use a switch statement for room type*/