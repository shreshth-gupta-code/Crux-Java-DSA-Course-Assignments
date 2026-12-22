package assignment_6;

import java.util.Scanner;

public class BoardpathCountPrint {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int m = sc.nextInt();
		
		System.out.println("\n"+bpCountPrint(n, m, ""));
		
		sc.close();
		
	}
	
	static int bpCountPrint(int n, int m, String s) {
		
		if(n == 0) {
			
			System.out.print(s+" ");
			return 1;
			
		}
		
		if(n < 0) {
			
			return 0;
			
		}
		
		int c = 0;
		
		for(int i = 1;i <= n && i <= m;i++) {
			
			c += bpCountPrint(n-i, m, s+i);
			
		}
		
		return c;
		
	}

}
