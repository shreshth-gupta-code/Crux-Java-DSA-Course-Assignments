package assignment_2;

import java.util.*;

public class LCM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int y = sc.nextInt();
		int lcm = x*y;
		while(y > 0) {
			int rem = x%y;
			x = y;
			y = rem;
		}
		lcm /= x;
		System.out.println(lcm);
		sc.close();

	}

}
