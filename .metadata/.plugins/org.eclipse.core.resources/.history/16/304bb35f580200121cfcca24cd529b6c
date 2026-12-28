package assignment_6;

import java.util.Scanner;

public class CountRemoveReplacehiPart_2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(countHi(s, 0));
		System.out.println(removeHi(s, "", 0));
		System.out.println(replaceHi(s, "", 0));
		sc.close();
		
	}
	
	static int countHi(String s, int i) {
		
		if(i == s.length()) {
			return 0;
		}
		if(s.charAt(i) == 'h') {
			if(i + 1 < s.length() && s.charAt(i+1) == 'i') {
				if(i + 2 < s.length() && s.charAt(i+2) == 't') {
					return countHi(s, i+3);
				} else {
					return 1+countHi(s, i+2);
				}
			}
		}
		return countHi(s, i+1);
		
	}
	
	static String removeHi(String s, String ans, int i) {
		if(i == s.length()) {
			return ans;
		}
		if(s.charAt(i) == 'h') {
			if(i + 1 < s.length() && s.charAt(i+1) == 'i') {
				if(i + 2 < s.length() && s.charAt(i+2) == 't') {
					return removeHi(s, ans+s.charAt(i), i+1);
				} else {
					return removeHi(s, ans, i+2);
				}
			}
		}
		return removeHi(s, ans+s.charAt(i), i+1);
	}
	
	static String replaceHi(String s, String ans, int i) {
		if(i == s.length()) {
			return ans;
		}
		if(s.charAt(i) == 'h') {
			if(i + 1 < s.length() && s.charAt(i+1) == 'i') {
				if(i + 2 < s.length() && s.charAt(i+2) == 't') {
					return replaceHi(s, ans+s.charAt(i), i+1);
				} else {
					return replaceHi(s, ans+"bye", i+2);
				}
			}
		}
		return replaceHi(s, ans+s.charAt(i), i+1);
	}

}
