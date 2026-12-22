package assignment_6;

import java.util.Scanner;

public class OddEvenUsingRecursion {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		if(n % 2 == 0) {
			
			eoprint(n, n-1);
			
		} else {
			
			eoprint(n, n);
			
		}
		
		sc.close();

	}
	
	static void eoprint(int limit, int n) {
		
		if(limit < n) {
			
			return;
			
		}
		
		System.out.println(n);
		
		if(n == 1) {
			
			eoprint(limit, n+1); 
			
			return;
			
		}
		
		if(n % 2 == 0) {
			
			eoprint(limit, n+2);
			
			return;
			
		} else {
			
			eoprint(limit, n-2);
			
			return;
			
		}
		
	}

}
