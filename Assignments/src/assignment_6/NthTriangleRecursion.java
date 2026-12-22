package assignment_6;

import java.util.Scanner;

public class NthTriangleRecursion {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		System.out.println(nTriRecursion(n));
		
		sc.close();

	}
	
	static int nTriRecursion(int n) {
		
		if(n == 1) {
			
			return 1;
			
		}
		
		return n + nTriRecursion(n-1);
		
	}

}
