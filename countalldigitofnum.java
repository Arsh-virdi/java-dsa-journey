package com.project;
import java.util.Scanner;
public class countalldigitofnum {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int temp = n;
	int ocount = 0;
	while(temp>0) {
		int digit = temp%10;
		if(digit%2!=0) {
			ocount++;
		}
		temp/=10;
	}
	System.out.print(ocount);
}
}
