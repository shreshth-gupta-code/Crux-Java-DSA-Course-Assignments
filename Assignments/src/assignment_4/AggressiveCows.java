package assignment_4;

import java.util.Arrays;
import java.util.Scanner;

public class AggressiveCows {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int noc = sc.nextInt();
		int[] x = new int[n];

		for (int i = 0; i < n; i++) {

			x[i] = sc.nextInt();

		}

		Arrays.sort(x);

		System.out.println(cowsArrangement(x, noc));

		sc.close();

	}

	public static int cowsArrangement(int[] x, int noc) {

		int n = x.length;
		int lo = 0, hi = x[n - 1] - x[0];
		int gap = 0;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (isitpossible(noc, x, mid)) {
				gap = mid;
				lo = mid + 1;
			} else {
				hi = mid - 1;
			}
		}
		return gap;

	}

	private static boolean isitpossible(int noc, int[] x, int mid) {
		// TODO Auto-generated method stub
		int cs = x[0];
		int c = 1;
		for (int i = 1; i < x.length; i++) {
			if (x[i] - cs >= mid) {
				cs = x[i];
				c++;
			}
			if (c >= noc) {
				return true;
			}
		}
		return false;
	}

}