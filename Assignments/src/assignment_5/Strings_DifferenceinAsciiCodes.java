package assignment_5;

import java.util.Scanner;

public class Strings_DifferenceinAsciiCodes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(asciiDifferenceGenerator(s));
		sc.close();
	}

	private static String asciiDifferenceGenerator(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < s.length()-1; i++) {
			sb.append(s.charAt(i));
			sb.append(s.charAt(i+1)-s.charAt(i));
		}
		sb.append(s.charAt(s.length()-1));
		return sb.toString();
	}

}
