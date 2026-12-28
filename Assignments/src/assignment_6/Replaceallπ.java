package assignment_6;

import java.util.Scanner;

public class Replaceallπ {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- > 0) {
			String s = sc.nextLine();
			System.out.println(resultString(s, "", 0));
		}
		sc.close();

	}
	
	private static String resultString(String s, String ans, int i) {
		// TODO Auto-generated method stub
		if(i == s.length()) {
			return ans;
		}
		if(s.charAt(i) == 'p') {
			if(s.charAt(i+1) == 'i') {
				return resultString(s, ans+"3.14", i+2);
			}
		}
		return resultString(s, ans+s.charAt(i), i+1);
	}

	@SuppressWarnings("unused")
	private static String resString(String s) {
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == 'p') {
				if(s.charAt(i+1) == 'i') {
					sb.append(3.14);
					i++;
				} else {
					sb.append('p');
				}
			} else {
				sb.append(s.charAt(i));
			}
		}
		return sb.toString();
		
	}

}
