package com.project;
import java.util.Scanner;
public class greaternumfunc {
public static int Greaternum(int a,int b){
	if(a>b) {
		return a;
	}else {
		return b;
	}
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int greater = Greaternum(a,b);
	System.out.print(greater);
}
}
