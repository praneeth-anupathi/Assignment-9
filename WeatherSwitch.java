package com.codegnan.controlstatements;

import java.util.Scanner;

public class WeatherSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int code = sc.nextInt();
		int temp = sc.nextInt();
		String res =null;
		switch(code) {
		case 1 :
			res="Sunny";
			System.out.println(res);
			break;
		case 2 :
			res="Rainy";
			System.out.println(res);
			break;
		case 3 :
			if(temp>=10) {
				System.out.println("Stormy");
			}else {
		    if(temp<10) {
		    	System.out.println("Severe Warning");
		    }
			}
			break;
			
		default:
			System.out.println("Invalid Condition");
		}

	}

}
/*
A weather app issues alerts based on:
•	Condition code:
.	1 = Sunny
.	2 = Rainy
.	3 = Stormy
•	Temperature (in °C):
.	If condition is Stormy and temperature < 10°C, print "Severe Warning"
.	Otherwise, print the condition name.
.	If the code is not 1–3, print "Invalid Condition".

🔹 Input Format:
Two integers:
code (1 to 3) and temp (−20 to 50), separated by space.

🔹 Output Format:
A single string:
"Sunny", "Rainy", "Stormy", "Severe Warning", or "Invalid Condition"

 Example Input:
1 20

Example Output:
Sunny*/