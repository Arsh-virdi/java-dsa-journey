package com.project;
import java.util.Scanner;
public class factorialfunction {
public static void printFactorial(int n) {
	int factorial = 1;
	
	if(n==0 || n == 1) {
		System.out.println("1");
	}
	for(int i=2;i<=n;i++) {
		factorial*=i;
	}
	System.out.println(factorial);
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	printFactorial(5);
}
}
