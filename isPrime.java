package com.project;
import java.util.Scanner;
public class isPrime {
public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	if(n==0 || n==1) {
		System.out.println("invalid input");
		return;
	}
	int isPrime = 1;
	for(int i=2;i*i<=n;i++) {
		if(n%i==0) {
			isPrime = 0;
		}
	}
	if(isPrime == 1) {
		System.out.println("Prime");
	}else {
		System.out.println("Not Prime");
	}
}
}
