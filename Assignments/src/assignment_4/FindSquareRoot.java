package assignment_4;

import java.util.Scanner;

public class FindSquareRoot {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		long n = sc.nextLong();
		
		if(sqrRoot(n) != -1) {
			
			System.out.println(sqrRoot(n));
		
		} else {
			
			System.out.println("NaN");
			
		}
		
		sc.close();

	}
	
	public static int sqrRoot(long n) {
		
		if(n == 0) {
			
			return 0;
			
		}
		
		for(int i = 1;i <= n;i++) {
			
			if(n/i == i) {
				
				return i;
				
			} else if(n/i < i) {
				
				return i-1;
				
			}
			
		}
		
		return -1;
		
	}

}
