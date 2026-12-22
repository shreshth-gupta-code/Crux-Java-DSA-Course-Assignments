package assignment_3;

import java.util.Scanner;

public class MaximumCircularSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int tt = sc.nextInt();
		for(int tc = 0;tc < tt;tc++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for(int i = 0;i < n;i++) {
				arr[i] = sc.nextInt();
			}
			System.out.println(maxCircularSum(arr));
		}
		sc.close();

	}
	
	static int maxCircularSum(int[] arr) {
		
		int n = arr.length;
		int totalsum = arr[0];
		int maxsum = arr[0];
		int minsum = arr[0];
		int maxglosum = arr[0];
		int minglosum = arr[0];
		for(int i = 1;i < n;i++) {
			
			totalsum += arr[i];
			maxsum = Math.max(arr[i], maxsum+arr[i]);
			minsum = Math.min(arr[i], minsum+arr[i]);
			maxglosum = Math.max(maxsum, maxglosum);
			minglosum = Math.min(minglosum, minsum);
			
		}
		
		if(maxglosum < 0) {
			
			return maxglosum;
			
		}
		
		return Math.max(maxglosum, (totalsum - minglosum));
		
	}

}
