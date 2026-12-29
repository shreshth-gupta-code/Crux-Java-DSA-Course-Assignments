package assignment_5;

import java.util.Scanner;

public class Strings_ToggleCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(caseToggler(s));
		sc.close();
	}

	private static String caseToggler(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		for(int i = 0;i < s.length(); i++) {
			if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
				sb.append((char)(s.charAt(i)-32));
			} else if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
				sb.append((char)(s.charAt(i)+32));
			} else {
				sb.append(s.charAt(i));
			}
		}
		return sb.toString();
	}

}
