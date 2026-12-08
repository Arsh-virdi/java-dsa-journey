package com.project;
import java.util.Scanner;
public class butterfly {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int row;
	for(int i=1;i<=2*n;i++) {
		if(i<=n) {
			row = i;
		}
		else {
			row = 2*n-i+1;
		}
		for(int j=1;j<=row;j++) {
			System.out.print("*");
		}
		for(int j=1;j<=2*(n-row);j++) {
			System.out.print(" ");
		}
		for (int j = 1; j <= row; j++) {
            System.out.print("*");
        }
		System.out.println();
	}
	}
}