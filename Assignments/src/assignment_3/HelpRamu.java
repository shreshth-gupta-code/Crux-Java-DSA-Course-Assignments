package assignment_3;

import java.util.Scanner;

public class HelpRamu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int tt = sc.nextInt();
		for(int t = 0;t < tt;t++) {
			int c1 = sc.nextInt();
			int c2 = sc.nextInt();
			int c3 = sc.nextInt();
			int c4 = sc.nextInt();
			int n = sc.nextInt();
			int m = sc.nextInt();
			int[] r = new int[n];
			int[] c = new int[m];
			for(int i = 0;i < n;i++) {
				r[i] = sc.nextInt();
			}
			for(int i = 0;i < m;i++) {
				c[i] = sc.nextInt();
			}
			System.out.println(totCost(c1, c2, c3, c4, r, c));
		}
		sc.close();

	}
	
	static int totCost(int c1, int c2, int c3, int c4, int[] r, int[] c) {
		
		int t = 0, ta = 0;
		for(int i = 0;i < r.length;i++) {
			r[i] = Math.min((r[i]*c1), c2);
			t += r[i];
		}
		ta += Math.min(t, c3);
		for(int i = 0;i < c.length;i++) {
			c[i] = Math.min((c[i]*c1), c2);
			t += c[i];
		}
		ta += Math.min(t, c3);
		ta = Math.min(ta, c4);
		return ta;
		
	}

}
