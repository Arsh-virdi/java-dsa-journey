package com.project;
import java.util.Scanner;
public class oddsumfunc {
public static void PrintOddsum(int n){
	int oddsum = 0;
	for(int i=1;i<=n;i++) {
		if(i%2!=0) {
			oddsum += i;
		}
	}
	System.out.print(oddsum);
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	PrintOddsum(n);
}
}
