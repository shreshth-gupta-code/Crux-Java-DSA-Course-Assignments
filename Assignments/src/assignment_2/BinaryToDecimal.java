package assignment_2;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int b = sc.nextInt();
		int base = 1;
		int d = 0;
		while(b > 0) {
			int rem = b%10;
			d += base*rem;
			b /= 10;
			base *= 2;
		}
		System.out.println(d);
		sc.close();

	}

}
