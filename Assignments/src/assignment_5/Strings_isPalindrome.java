package assignment_5;

import java.util.Scanner;

public class Strings_isPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(isPalindromic(s));
		sc.close();
	}

	private static boolean isPalindromic(String s) {
		// TODO Auto-generated method stub
		for(int i = 0; i < s.length()/2; i++) {
			if(s.charAt(i) != s.charAt(s.length()-i-1)) {
				return false;
			}
		}
		return true;
	}

}
