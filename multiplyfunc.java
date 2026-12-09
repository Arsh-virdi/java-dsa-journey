package com.project;
import java.util.Scanner;
public class multiplyfunc {
public static int calculateProduct(int a,int b) {
	return a*b;
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int sum = calculateProduct(a,b);
	System.out.println(sum);
}
}
