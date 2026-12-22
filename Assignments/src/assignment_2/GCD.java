package assignment_2;

import java.util.*;

public class GCD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int y = sc.nextInt();
		while(y > 0) {
			int rem = x%y;
			x = y;
			y = rem;
		}
		System.out.println(x);
		sc.close();

	}

}
