package assignment_5;

import java.util.Scanner;

public class Strings_OddEvenCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(stringOddEvenConversion(s));
		sc.close();
	}

	private static String stringOddEvenConversion(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < s.length(); i++) {
			if(i % 2 == 0) {
				sb.append((char)(s.charAt(i)+1));
			} else {
				sb.append((char)(s.charAt(i)-1));
			}
		}
		return sb.toString();
	}

}
