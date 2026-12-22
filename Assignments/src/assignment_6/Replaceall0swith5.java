package assignment_6;

import java.util.Scanner;

public class Replaceall0swith5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int res = replace0to5(n);
		
		res = res == 0 ? 5:res;
		
		System.out.println(res);
		
		sc.close();

	}
	
	static int replace0to5(int n) {
		
		if(n == 0) {
			
			return 0;
			
		}
		
		int d = n % 10;
		
		if(d == 0) {
			
			d = 5;
			
		}
		
		return replace0to5(n/10)*10 + d;
		
	}

}
