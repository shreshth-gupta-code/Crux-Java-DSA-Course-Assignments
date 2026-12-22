package assignment_2;

import java.util.*;

public class Inverseofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int p = 1;
		int res = 0;
		while(n > 0) {
			int rem = n%10;
			res += (p*(int)Math.pow(10, rem - 1));
			p++;
			n /= 10;
		}
		System.out.println(res);
		sc.close();

	}

}
