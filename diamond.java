package com.project;

public class diamond {
public static void main(String[] args) {
	int n=4;
	int row;
	for(int i=1;i<=2*n;i++) {
		if(i<=n) {
			row = i;
		}else {
			row = 2*n-i+1;
		}
		for(int j=1;j<=n-row;j++) {
			System.out.print(" ");
		}
		for(int j=1;j<=row;j++) {
			System.out.print("*");
		}
		for(int j=2;j<=row;j++) {
			System.out.print("*");
		}
		System.out.println();
	}
}
}
