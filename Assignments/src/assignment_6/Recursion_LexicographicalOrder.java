package assignment_6;

import java.util.Scanner;

public class Recursion_LexicographicalOrder {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		lexiOrder(0, n);
		
		sc.close();
		
	}
	
	static void lexiOrder(int n, int lim) {
		
		if(n > lim) {
			
			return;
			
		}
		
		System.out.print(n+" ");
		
		int i = 0;
		
		if(n == 0) {
			
			i++;
			
		}
		
		for(;i <= 9;i++) {
			
			lexiOrder(n*10+i, lim);
			
		}
		
	}

}
