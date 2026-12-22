package assignment_6;

import java.util.Scanner;

public class GenerateParenthesis {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		parenthesis(n, 0, 0, "");
		
		sc.close();
		
	}
	
	static void parenthesis(int n,int l, int r, String s) {
		
		if(l > n || r > l) {
			
			return;
			
		}
		
		if(l == n && r == l) {
			
			System.out.println(s);
			
		}
		
		parenthesis(n, l, r+1, s+")");
		parenthesis(n, l+1, r, s+"(");
		
	}

}
