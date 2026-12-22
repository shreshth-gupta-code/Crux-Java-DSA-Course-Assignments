package assignment_6;

import java.util.Scanner;

public class Recursion_KeypadCodes {

	public static void main(String[] args) {

		String[] kp = {"", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wx", "yz"};
		
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		System.out.println("\n"+keypadCodes(kp, s, 0, ""));
		
		sc.close();
		
	}
	
	static int keypadCodes(String[] kp, String s, int idx, String ans) {
		
		if(idx == s.length()) {
			
			System.out.print(ans+" ");
			return 1;
			
		}
		
		int id = s.charAt(idx)-'0';
		
		int n = 0;
		
		for(int i = 0;i < kp[id].length();i++) {
			
			n += keypadCodes(kp, s, idx+1, ans+kp[id].charAt(i));
			
		}
		
		return n;
		
	}

}