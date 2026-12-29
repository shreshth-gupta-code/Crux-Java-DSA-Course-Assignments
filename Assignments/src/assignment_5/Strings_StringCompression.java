package assignment_5;

import java.util.Scanner;

public class Strings_StringCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(stringCompressor(s));
		sc.close();
	}

	private static String stringCompressor(String s) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();
		char ch = s.charAt(0);
		int count = 1;
		for(int i = 1; i < s.length(); i++) {
			if(s.charAt(i) != ch) {
				sb.append(ch);
				if(count > 1) {
					sb.append(count);
				}
				count = 1;
				ch = s.charAt(i);
			} else {
				count++;
			}
		}
		sb.append(ch);
		if(count > 1) {
			sb.append(count);
		}
		return sb.toString();
	}

}
