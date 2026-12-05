package com.project;
import java.util.Scanner;
public class tableofn {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int m = sc.nextInt();
	int table;
	for(int i=1;i<=m;i++) {
		table = n*i;
		System.out.println(table);
	}
}
}
