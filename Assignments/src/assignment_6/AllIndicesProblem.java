package assignment_6;

import java.util.Scanner;

public class AllIndicesProblem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		int m = sc.nextInt();
		
		allIdx(arr, m, 0);
		
		sc.close();
		
	}
	
	static void allIdx(int[] arr, int m, int idx) {
		
		if(idx == arr.length) {
			
			return;
			
		}
		
		if(arr[idx] == m) {
			
			System.out.print(idx+" ");
			
		}
		
		allIdx(arr, m, idx+1);
		
	}

}
