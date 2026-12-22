package assignment_6;

import java.util.Scanner;

public class Recursion_Twins {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String st = sc.next();
		System.out.println(noofTwins(st, 0));
		sc.close();

	}

	public static int noofTwins(String st, int i) {
		// TODO Auto-generated method stub
		if(i+2 == st.length()) {
			return 0;
		}
		int c = 0;
		if(st.charAt(i) == st.charAt(i+2)) {
			c++;
		}
		return c+noofTwins(st, i+1);
	}

}
