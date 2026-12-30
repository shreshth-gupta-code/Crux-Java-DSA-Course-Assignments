package assignment_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MappedStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		List<String> anslist = new ArrayList<>();
		allPossibleWord(s, anslist, "");
		for(String ans : anslist) {
			System.out.println(ans);
		}
		sc.close();
	}

	private static void allPossibleWord(String s, List<String> anslist, String ans) {
		// TODO Auto-generated method stub
		if(s.length() == 0) {
			anslist.add(ans);
			return;
		}
		for(int i = 1; i <= s.length(); i++) {
			int x = Integer.parseInt(s.substring(0, i));
			if(x > 26 || x < 1) {
				continue;
			}
			allPossibleWord(s.substring(i), anslist, ans+((char)(x+64)));
		}
	}
	
}
