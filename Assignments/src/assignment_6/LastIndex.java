package assignment_6;

import java.util.Scanner;

public class LastIndex {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		int m = sc.nextInt();
		
		System.out.println(lastIdx(arr, n-1, m));
		
		sc.close();
		
	}
	
	static int lastIdx(int[] arr, int n, int m) {
		
		if(n < 0) {
			
			return -1;
			
		}
		
		if(arr[n] == m) {
			
			return n;
			
		}
		
		return lastIdx(arr, n-1, m);
		
	}

}
