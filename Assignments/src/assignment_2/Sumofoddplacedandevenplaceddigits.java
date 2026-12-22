package assignment_2;

import java.util.*;

public class Sumofoddplacedandevenplaceddigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int es = 0, os = 0;
		int c = 1;
		while(n > 0) {
			int d = n%10;
			if(c%2 == 0) {
				es += d;
			} else {
				os += d;
			}
			c++;
			n /= 10;
		}
		System.out.println(os);
		System.out.println(es);
		sc.close();

	}

}
