package assignment_2;

import java.util.Scanner;

public class BostonNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(isBostonNumber(n));
		sc.close();

	}
	
	static int isBostonNumber(int n) {
		
		int sdn = sumOfDigits(n);
		int sdpf = sumOfDigitsOfPrimeFactors(n);
		return sdn == sdpf ? 1 : 0;
		
	}
	
	static int sumOfDigits(int n) {
		
		int s = 0;
		while(n > 0) {
			int d = n%10;
			s += d;
			n /= 10;
		}
		return s;
		
	}
	
	static int sumOfDigitsOfPrimeFactors(int n) {
		
		if(n == 0 || n == 1) return 0;
		int pf = 2, sum = 0;
		while(n > 1) {
			if(n%pf == 0) {
				sum += sumOfDigits(pf);
				n /= pf;
			} else {
				pf++;
			}
		}
		return sum;
		
	}

}
