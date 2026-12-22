package assignment_2;

import java.util.Scanner;

public class OddandEvenbackinDelhi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int es, os, dn;
		int t = sc.nextInt();
		for(int i = 1;i <= t;i++) {
			int cn = sc.nextInt();
			es = 0;
			os = 0;
			dn = 1;
			while(cn > 0) {
				int d = cn%10;
				if(dn%2 == 0) {
					es += d;
				} else {
					os += d;
				}
				cn /= 10;
				dn++;
			}
			if(os%3 == 0 || es%4 == 0) {
				System.out.println("Yes");
			} else {
				System.out.println("No");
			}
		}
		sc.close();

	}

}
