package assignment_3;

import java.util.Scanner;

public class MaximumSumPathinTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int tt = sc.nextInt();
		for(int t = 0;t < tt;t++) {
			int n1 = sc.nextInt();
			int n2 = sc.nextInt();
			int[] ar1 = new int[n1];
			int[] ar2 = new int[n2];
			for(int i = 0;i < n1;i++) {
				ar1[i] = sc.nextInt();
			}
			for(int i = 0;i < n2;i++) {
				ar2[i] = sc.nextInt();
			}
			System.out.println(maxSumPath2Arrays(ar1, ar2));
		}
		sc.close();

	}
	
	static int maxSumPath2Arrays(int[] ar1, int[] ar2) {
		
		int msp = 0;
		int a1sp = 0;
		int a2sp = 0;
		int j = 0;
		int k = 0;
		while(j < ar1.length || k < ar2.length) {
			if(j >= ar1.length) {
				a2sp += ar2[k];
				k++;
			} else if(k >= ar2.length) {
				a1sp += ar1[j];
				j++;
			} else {
				if(ar1[j] < ar2[k]) {
					a1sp += ar1[j];
					j++;
				} else if(ar1[j] > ar2[k]) {
					a2sp += ar2[k];
					k++;
				} else {
					msp += Math.max(a1sp, a2sp) + ar1[j];
					a1sp = 0;
					a2sp = 0;
					j++;
					k++;
				}
 			}
		}
		msp += Math.max(a1sp, a2sp);
		return msp;
		
	}

}
