package assignment_6;

import java.util.Scanner;

public class Recursion_ConvertStringtoInteger {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		System.out.println(strToInt(s, s.length()-1));
		
		sc.close();
		
	}
	
	static long strToInt(String s, int idx) {
		
		if(idx < 0) {
			
			return 0;
			
		}
		
		int d = s.charAt(idx)-'0';
		
		return strToInt(s, idx-1)*10 + d;
		
	}

}