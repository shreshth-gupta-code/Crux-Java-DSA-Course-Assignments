package assignment_3;

import java.util.Scanner;

public class ProductofArrayExceptSelfwd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		long[] output = prodoAESWD(arr);
		for(int i = 0;i < n;i++) {
			System.out.println(output[i]);
		}
 		sc.close();

	}
	
	static long[] prodoAESWD(int[] arr) {
		
		long[] output = new long[arr.length];
		int nz = 0;
		long prod = 1;
		for(int i = 0;i < arr.length;i++) {
			if(arr[i] == 0) nz++;
			else prod *= arr[i];
		}
		if(nz > 1) {
			for(int i = 0;i < output.length;i++) {
				output[i] = 0;
			}
		} else if(nz == 1) {
			for(int i = 0;i < output.length;i++) {
				if(arr[i] == 0) output[i] = prod;
				else output[i] = 0;
			}
		} else {
			for(int i = 0;i < output.length;i++) {
				output[i] = prod/arr[i];
			}
		}
		return output;
		
	}

}
