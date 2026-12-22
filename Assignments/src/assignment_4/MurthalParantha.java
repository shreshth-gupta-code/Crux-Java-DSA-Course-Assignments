package assignment_4;

import java.util.Arrays;
import java.util.Scanner;

public class MurthalParantha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int nop = sc.nextInt();
		int l = sc.nextInt();
		int[] cook = new int[l];
		for (int i = 0; i < l; i++) {
			cook[i] = sc.nextInt();
		}
		Arrays.sort(cook);
		System.out.println(timeRequired(nop, cook));
		sc.close();

	}

	public static int timeRequired(int nop, int[] cook) {
		// TODO Auto-generated method stub
		int lo = 0, hi = 0;
		for (int i = 0; i < nop; i++) {
			hi += cook[0] * (i + 1);
		}
		int time = 0;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (isitPossible(nop, cook, mid)) {
				time = mid;
				hi = mid - 1;
			} else {
				lo = mid + 1;
			}
		}
		return time;
	}

	private static boolean isitPossible(int nop, int[] cook, int mid) {
		// TODO Auto-generated method stub
		int totalp = 0;
		for (int i = 0; i < cook.length; i++) {
			int tt = cook[i];
			for (int j = 2; tt <= mid; j++) {
				totalp++;
				tt += cook[i] * j;
			}
		}
		return totalp >= nop;
	}

}
