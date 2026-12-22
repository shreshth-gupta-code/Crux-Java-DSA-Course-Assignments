package assignment_3;

import java.util.Scanner;

public class VonNeumanLovesBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		long b;
		for(int q = 1;q <= t;q++) {
			b = sc.nextLong();
			System.out.println(convertToDecimal(b));
		}
		sc.close();

	}
	
	static long convertToDecimal(long b) {
		
		long base = 1;
		long d = 0;
		int rem;
		while(b > 0) {
			rem = (int)b%10;
			d += rem*base;
			b /= 10;
			base *= 2;
		}
		return d;
		
	}

}