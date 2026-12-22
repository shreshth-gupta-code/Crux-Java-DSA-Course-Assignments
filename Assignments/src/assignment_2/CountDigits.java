package assignment_2;

import java.util.*;

public class CountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int c = sc.nextInt();
		int count = 0;
		while(n > 0) {
			int d = n%10;
			if(d == c) {
				count++;
			}
			n /= 10;
		}
		System.out.println(count);
		sc.close();

	}

}
