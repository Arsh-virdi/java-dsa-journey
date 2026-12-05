package com.project;
import java.util.Scanner;
public class factorial {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	if (n < 0) {
        System.out.println("Invalid input");
        return;
    }

    if (n == 0 || n == 1) {
        System.out.println(1);
        return;
    }
	long fact = 1;
	for(int i=2;i<=n;i++){
		fact *= i;
	}
	System.out.println(fact);
}
}
