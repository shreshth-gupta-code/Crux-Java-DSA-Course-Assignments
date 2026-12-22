package assignment_3;

import java.util.Scanner;

public class RainWaterTrapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int tt = sc.nextInt();
		for(int t = 0;t < tt;t++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for(int i = 0;i < n;i++) {
				arr[i] = sc.nextInt();
			}
			System.out.println(tappingRain(arr));
		}
		sc.close();

	}
	
	static long tappingRain(int[] arr) {
		
		long water = 0;
		int n = arr.length;
		int[] left = new int[n];
		left[0] = arr[0];
		int right = arr[n-1];
		for(int i = 1;i < n;i++) {
			left[i] = Math.max(arr[i], left[i-1]);
		}
		left[n-1] = Math.min(left[n-1], right);
		for(int i = n-2;i >= 0;i--) {
			right = Math.max(right, arr[i]);
			left[i] = Math.min(right, left[i]);
			water += left[i]-arr[i];
		}
		return water;
		
	}

}
