package assignment_5;

import java.util.Scanner;

public class CanYouReadThis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		wordSplit(s);
		sc.close();
	}

	private static void wordSplit(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		sb.append(s.charAt(0));
		for(int i = 1; i<s.length();i++) {
			if(s.charAt(i) >= 'A' && s.charAt(i) <='Z') {
				System.out.println(sb);
				sb.setLength(0);
			} 
			sb.append(s.charAt(i));
		}
		System.out.println(sb);
	}

}
