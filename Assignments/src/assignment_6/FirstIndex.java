package assignment_6;

import java.util.Scanner;

public class FirstIndex {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		int m = sc.nextInt();
		
		System.out.println(firstIdx(arr, m, 0));
		
		sc.close();
		
	}
	
	static int firstIdx(int[] arr, int m, int idx) {
		
		if(idx == arr.length) {
			
			return -1;
			
		}
		
		if(arr[idx] == m) {
			
			return idx;
			
		}
		
		return firstIdx(arr, m, idx+1);
		
	}

}