package com.project;
import java.util.Scanner;
public class largestdigitinnum {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int temp = Math.abs(n);
	int max = 0;
	while(temp>0) {
		int digit = temp%10;
		if(digit>max) {
			max = digit;
		}
		temp /= 10;
	}
	System.out.print(max);
}
}
