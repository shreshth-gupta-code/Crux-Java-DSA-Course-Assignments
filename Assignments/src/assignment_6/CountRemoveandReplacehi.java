package assignment_6;

import java.util.Scanner;

public class CountRemoveandReplacehi {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(countnoofHi(s, 0));
		System.out.println(removeallHi(s, "", 0));
		System.out.println(replaceallHi(s, "", 0));
		sc.close();
		
	}
	
	private static String replaceallHi(String s, String ans, int i) {
		// TODO Auto-generated method stub
		if(i == s.length()) {
			return ans;
		}
		if(s.charAt(i) == 'h') {
			if(i < s.length()-1 && s.charAt(i+1) == 'i') {
				return replaceallHi(s, ans+"bye", i+2);
			}
		}
		return replaceallHi(s, ans+s.charAt(i), i+1);
	}

	private static String removeallHi(String s, String ans, int i) {
		// TODO Auto-generated method stub
		if(i == s.length()) {
			return ans;
		}
		if(s.charAt(i) == 'h') {
			if(i < s.length()-1 && s.charAt(i+1) == 'i') {
				return removeallHi(s, ans, i+2);
			}
		}
		return removeallHi(s, ans+s.charAt(i), i+1);
	}

	private static int countnoofHi(String s, int i) {
		// TODO Auto-generated method stub
		if(i == s.length()) {
			return 0;
		}
		if(s.charAt(i) == 'h') {
			if(i < s.length()-1 && s.charAt(i+1) == 'i') {
				return 1+countnoofHi(s, i+2);
			}
		}
		return countnoofHi(s, i+1);
	}

	@SuppressWarnings("unused")
	private static int countHi(String s) {
		
		int c = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
			if(s.charAt(i) == 'h') {
				if(i < s.length() - 1 && s.charAt(i+1) == 'i') {
					c++;
					i++;
				}
			}
			
		}
		
		return c;
		
	}
	
	static String removeHi(String s) {
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == 'h') {
				if(i < s.length() - 1 && s.charAt(i+1) == 'i') {
					i++;
				} else {
					sb.append(s.charAt(i));
				}
			} else {
				sb.append(s.charAt(i));
			}
		}
		return sb.toString();
		
	}
	
	static String replaceHi(String s) {
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == 'h') {
				if(i < s.length() - 1 && s.charAt(i+1) == 'i') {
					i++;
					sb.append("bye");
				} else {
					sb.append(s.charAt(i));
				}
			} else {
				sb.append(s.charAt(i));
			}
		}
		return sb.toString();
		
	}

}
