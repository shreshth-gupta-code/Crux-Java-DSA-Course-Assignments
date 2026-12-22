package assignment_3;

import java.util.Scanner;

public class CalculateTheSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int nop = sc.nextInt();
		int[] op = new int[nop];
		for(int i = 0;i < nop;i++) {
			op[i] = sc.nextInt();
		}
		System.out.println(SumAftOps(arr, op));
		sc.close();

	}
	
	static long SumAftOps(int[] arr, int[] op) {
		
		long ans = 0;
		for(int i = 0;i < op.length;i++) {
			int[] arrn = new int[arr.length];
			for(int j = 0;j < arr.length;j++) {
				arrn[j] = arr[j]+arr[(j-op[i]) >= 0? (j-op[i]):arr.length+(j-op[i])];
			}
			arr = arrn;
		}
		for(int i = 0;i < arr.length;i++) {
			ans += arr[i]; 
		}
		ans %= (long)Math.pow(10,9)+7;
		return ans;
		
	}

}
