package assignment_3;

import java.util.Scanner;

public class ProductofArrayExceptSelfwod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		long[] output = prodoAESWoD(arr);
		for(int i = 0;i < n-1;i++) {
			System.out.print(output[i]+" ");
		}
		System.out.println(output[n-1]);
 		sc.close();

	}
	
	static long[] prodoAESWoD(int[] arr) {
		
		long[] left = new long[arr.length];
		left[0] = 1;
		long right = 1;
		for(int i = 1;i < left.length;i++) {
			left[i] = left[i-1]*arr[i-1];
		}
		for(int i = arr.length - 2;i >= 0;i--) {
			right *= arr[i+1];
			left[i] = left[i]*right;
		}
		return left;
	}

}
