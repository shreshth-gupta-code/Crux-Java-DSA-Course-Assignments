package assignment_5;

import java.util.Scanner;

public class PlayingwithGoodString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(lengthofLongestGoodSubstring(s));
		sc.close();
	}

	private static int lengthofLongestGoodSubstring(String s) {
		// TODO Auto-generated method stub
		int maxcount = 0;
		int count = 0;
		for(int i = 0; i< s.length(); i++) {
			if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
				count++;
			} else {
				maxcount = Math.max(maxcount, count);
				count = 0;
			}
		}
		maxcount = Math.max(maxcount, count);
		return maxcount;
	}

}
