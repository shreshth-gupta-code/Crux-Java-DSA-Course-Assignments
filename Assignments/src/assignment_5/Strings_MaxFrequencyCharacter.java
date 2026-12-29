package assignment_5;

import java.util.HashMap;
import java.util.Scanner;

public class Strings_MaxFrequencyCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		System.out.println(maxAppearedChar(s));
		sc.close();
	}

	private static char maxAppearedChar(String s) {
		// TODO Auto-generated method stub
		HashMap<Character, Integer> freq = new HashMap<>();
		for(int i = 0; i < s.length(); i++) {
			freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0)+1);
		}
		char maxappchar = s.charAt(0);
		int maxfreq = 0;
		for(char ch : freq.keySet()) {
			if(freq.get(ch) > maxfreq) {
				maxappchar = ch;
				maxfreq = freq.get(ch);
			}
		}
		return maxappchar;
	}

}
