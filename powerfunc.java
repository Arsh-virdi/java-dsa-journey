package com.project;
import java.util.Scanner;
public class powerfunc {
public static double power(double x,int n){
	double result  = 1;
	if(n>=0) {
		for(int i=1;i<=n;i++) {
			result *= x;
		}
		}else {
            for (int i = 1; i <= -n; i++) {
                result /= x;
            }
	}
		return result;
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter base (x): ");
    double x = sc.nextDouble();

    System.out.print("Enter exponent (n): ");
    int n = sc.nextInt();
    double ans = power(x, n);
    System.out.println(x + " raised to the power " + n + " = " + ans);

    sc.close();
}
}
