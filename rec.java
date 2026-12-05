package com.project;
import java.util.Scanner;
public class rec {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int m = sc.nextInt();
	int n = sc.nextInt();
	for(int i=0;i<m;i++) {
		for(int j=0;j<n;j++) {
			System.out.print("* ");
		}
		System.out.print("\n");
	}
}
}
