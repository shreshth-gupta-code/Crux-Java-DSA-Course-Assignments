package assignment_6;

import java.util.Scanner;

public class Recursion_Subsequences {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		System.out.println("\n"+recSubseq(s, "", 0));
		
		sc.close();
		
	}
	
	static int recSubseq(String s, String ans, int idx) {
		
		if(idx == s.length()) {
			
			System.out.print(ans+" ");
			return 1;
			
		}
		
		return recSubseq(s, ans, idx+1) + recSubseq(s, ans+s.charAt(idx), idx+1);
		
	}

}
