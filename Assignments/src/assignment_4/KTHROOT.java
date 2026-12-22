package assignment_4;

import java.util.Scanner;

public class KTHROOT {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int tt = sc.nextInt();
		
		for(int t = 0;t < tt;t++) {
			
			long n = sc.nextLong();
			int k = sc.nextInt();
			System.out.println(xskthRoot(n, k));
			
		}
		
		sc.close();

	}
	
	static long xskthRoot(long n, int k) {
		
		long x = 0;
		long res;
		long l = 0;
		long r = n;
		long m;
		
		while(l <= r) {
			
			m = l + (r-l)/2;
			res = (Math.pow(m, k) > (double)Long.MAX_VALUE? Long.MAX_VALUE:(long)Math.pow(m, k));
			if(res == n) {
				
				return m;
				
			} else if(res < n) {
				
				x = m;
				l = m + 1;
				
			} else {
				
				r = m - 1;
				
			}
			
		}
		
		return x;
		
	}

}
