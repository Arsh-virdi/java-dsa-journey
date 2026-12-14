package com.project;
import java.util.Scanner;
public class findtargetarr {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int target = sc.nextInt();
	int FindIndex[] = new int[n];
	for(int i=0;i<n;i++) {
		FindIndex[i] = sc.nextInt();
	}
	for(int i=0;i<n;i++) {
		if(FindIndex[i]==target) {
			System.out.print(i + " ");
		}
	}
}
}
