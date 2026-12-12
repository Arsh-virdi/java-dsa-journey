package com.project;
import java.util.Scanner;
public class votefunc {
public static int Eligible(int n) {
	if(n>18) {
		return 1;
	}
	return 0;
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	if(Eligible(n)==1) {
		System.out.print("Eligible to vote");
	}else {
		System.out.print("Not Eligible to vote");
	}
}
}
