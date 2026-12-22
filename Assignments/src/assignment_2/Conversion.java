package assignment_2;

import java.util.Scanner;

public class Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sb = sc.nextInt();
		int db = sc.nextInt();
		int sn = sc.nextInt();
		int dn = convertbase(sb, db, sn);
		System.out.println(dn);
		sc.close();

	}
	
	static int conbase(int sb, int db, int sn) {
		
		int dn = 0;
		int b = 1;
		while(sn > 0) {
			int rem = sn%db;
			dn += rem*b;
			sn /= db;
			b *= sb;
		}
		return dn;
		
	}
	
	static int convertbase(int sb, int db, int sn) {
		
		sn = conbase(sb, 10, sn);
		int dn = conbase(10, db, sn);
		return dn;
		
	}

}
