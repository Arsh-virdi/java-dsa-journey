package com.project;
import java.util.Scanner;
public class circlefunc {
public static float Circumference(int r) {
	float circum = 2 * 3.14f * r;
	return circum;
}
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int r = sc.nextInt();
	float cir = Circumference(r);
	System.out.print(cir);
	sc.close();
}
}
