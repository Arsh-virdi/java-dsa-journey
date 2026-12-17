package com.project;
import java.util.Scanner;
public class armstrong {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int temp = Math.abs(n);
	int digit = 0;
	while(temp>0) {
		digit++;
		temp/=10;
	}
	temp = Math.abs(n);
	int sum =0;
	while(temp>0) {
		int num = temp%10;
		int product = 1;
		for(int i=1;i<=digit;i++) {
			product *= num;
		}
		sum += product;
		temp /= 10;
	}
	if(sum == n) {
		System.out.print("true");
	}else {
		System.out.print("false");
	}
}
}
