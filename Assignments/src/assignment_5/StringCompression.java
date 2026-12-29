package assignment_5;

import java.util.Scanner;

public class StringCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(stringCompressor(s));
		sc.close();

	}

	private static String stringCompressor(String s) {
		// TODO Auto-generated method stub
		int count = 1;
		char ch = s.charAt(0);
		StringBuilder sb = new StringBuilder();
		for(int i = 1; i< s.length(); i++) {
			if(s.charAt(i) != ch) {
				sb.append(ch);
				sb.append(count);
				count = 1;
				ch = s.charAt(i);
			} else {
				count++;
			}
		}
		sb.append(ch);
		sb.append(count);
		return sb.toString();
	}

}
