package assignment_6;

import java.util.Scanner;

public class Singleinengineeringcollege {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] log = new int[n];
		for(int i = 0; i < n; i++) {
			log[i] = sc.nextInt();
		}
		int x = sc.nextInt();
		int max = log[0];
		for(int i = 1; i < n; i++) {
			max = Math.max(max, log[i]);
		}
		System.out.println(maxHeight(log, x, max, 0, 0));
		sc.close();
		
	}
	
	private static int maxHeight(int[] log, int x, int hi, int lo, int ans) {
		if(lo > hi) {
			return ans;
		}
		long tl = 0;
		int mid = lo + (hi-lo)/2;
		for(int i = 0; i < log.length;i++) {
			if(log[i] > mid) {
				tl += log[i] - mid;
			}
		}
		if(tl >= x) {
			ans = mid;
			return maxHeight(log, x, hi, mid+1, ans);
		}
		return maxHeight(log, x, mid-1, lo, ans);
	}

}