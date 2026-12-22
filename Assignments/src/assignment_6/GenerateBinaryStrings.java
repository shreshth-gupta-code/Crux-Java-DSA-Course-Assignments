package assignment_6;

import java.util.Scanner;

public class GenerateBinaryStrings {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int tt = sc.nextInt();
		
		sc.nextLine();
		
		for(int t = 0;t < tt;t++) {
		
			String s = sc.nextLine();
		
			generateBiStrings(s, "", 0);
		
		}
		
		sc.close();
		
	}
	
	static void generateBiStrings(String s, String ans, int idx) {
		
		if(idx == s.length()) {
			
			System.out.print(ans+" ");
			return;
			
		}
		
		if(s.charAt(idx) == '?') {
			
			generateBiStrings(s, ans+'0', idx+1);
			generateBiStrings(s, ans+'1', idx+1);
			
		} else {
			
			generateBiStrings(s, ans+s.charAt(idx), idx+1);
			
		}
		
	}

}
