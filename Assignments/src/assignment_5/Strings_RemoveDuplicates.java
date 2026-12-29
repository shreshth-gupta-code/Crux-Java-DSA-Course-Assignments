package assignment_5;

import java.util.Scanner;

public class Strings_RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(duplicateRemover(s));
		sc.close();
	}

	private static String duplicateRemover(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		sb.append(s.charAt(0));
		char ch = s.charAt(0);
		for(int i = 1; i < s.length(); i++) {
			if(ch != s.charAt(i)) {
				ch = s.charAt(i);
				sb.append(ch);
			}
		}
		return sb.toString();
	}

}
