package assignment_2;

import java.util.*;

public class Printreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int r = 0;
		while(n > 0) {
			int d = n%10;
			r = r*10 + d;
			n /= 10;
		}
		System.out.println(r);
		sc.close();

	}

}
