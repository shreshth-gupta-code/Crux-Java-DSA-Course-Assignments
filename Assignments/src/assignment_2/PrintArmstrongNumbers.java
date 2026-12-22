package assignment_2;

import java.util.Scanner;

public class PrintArmstrongNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		for(int i = n1;i <= n2;i++) {
			if(isarmstrong(i)) {
				System.out.println(i);
			}
		}
		sc.close();

	}
	
	static int noofdigit(int n) {
		
		int d = 0;
		while(n > 0) {
			d++;
			n /= 10;
		}
		return d;
		
	}
	
	static boolean isarmstrong(int n) {
		
		int n1 = n;
		int n2 = 0;
		int d = noofdigit(n);
		while(n > 0) {
			int rem = n%10;
			n2 += Math.pow(rem, d);
			n /= 10;
		}
		if(n2 == n1) {
			return true;
		} else {
			return false;
		}
		
	}

}
