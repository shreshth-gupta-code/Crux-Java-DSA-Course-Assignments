package assignment_6;

import java.util.Arrays;
import java.util.Scanner;

public class DictionaryOrderSmaller {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		char[] in = s.toCharArray();
		Arrays.sort(in);
		boolean[] visited = new boolean[in.length];
		dicordersmall(in, visited, s, "");
		sc.close();

	}
	
	static boolean print = true;

	private static void dicordersmall(char[] in, boolean[] visited, String s, String ans) {
		
		if(ans.equals(s)) {
			print = false;
			return;
		}
		if(ans.length() == s.length() && print) {
			System.out.println(ans);
			return;
		}
		for(int i = 0; i < in.length; i++) {
			if(!visited[i]) {
				visited[i] = true;
				dicordersmall(in, visited, s, ans+in[i]);
				visited[i] = false;
			}
		}
		
	}

}
