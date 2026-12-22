package assignment_2;

import java.util.Scanner;

public class ShoppingGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for(int i = 1;i <= t;i++) {
			int m = sc.nextInt();
			int n = sc.nextInt();
			int p = 1;
			while(true) {
				m -= p;
				p++;
				if(m < 0) {
					System.out.println("Harshit");
					break;
				}
				n -= p;
				p++;
				if(n < 0) {
					System.out.println("Aayush");
					break;
				}
			}
		}
		sc.close();

	}

}
