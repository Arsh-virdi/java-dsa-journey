package com.project;
import java.util.Scanner;
public class namefunction {
public static void printMyName(String name) {
	System.out.println(name);
	return;
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String name = sc.next();
	printMyName(name);
}
}
