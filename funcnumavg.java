package com.project;
import java.util.Scanner;
public class funcnumavg {
public static void Average(int n){
	float sum = 0;
	for(int i=1;i<=n;i++) {
		sum += i;
	}
	float average = sum/n;
	System.out.print(average);
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	Average(n);
}
}
