package com.project;
import java.util.Scanner;
public class posnegfunc {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int positive = 0;
	int negative = 0;
	int zero = 0;
	char choice;
	do {
		int num = sc.nextInt();
		if(num>0) {
			positive++;
		}else if(num<0) {
			negative++;
		}else {
			zero++;
		}
		System.out.print("Do you want to continue? (y/n): ");
		choice = sc.next().charAt(0);
	}while(choice == 'y' || choice == 'Y');
	System.out.println("Positive numbers " + positive);
	System.out.println("Negative numbers " + negative);
	System.out.println("Zero Count " + zero);
}
}
