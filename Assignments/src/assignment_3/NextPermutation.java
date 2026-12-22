package assignment_3;

import java.util.Scanner;

public class NextPermutation {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		nextPermutation(arr);
		
		for(int i = 0;i < n;i++) {
			
			System.out.print(arr[i]+" ");
			
		}
		
		sc.close();

	}
	
	public static void nextPermutation(int[] arr) {
		
		int n = arr.length;
		int x = 0;
		int temp;
		for(int i = n-1;i > 0;i--) {
			
			if(arr[i] > arr[i-1]) {
				
				x = i;
				break;
				
			}
			
		}
		
		if(x != 0) {
		
			for(int i = n-1;i >= x;i--) {
			
				if(arr[i] > arr[x-1]) {
				
					temp = arr[x-1];
					arr[x-1] = arr[i];
					arr[i] = temp;
					break;
				
				}
			
			}
		
		}
		
		for(int i = x;i <= x+(n-1-x)/2;i++) {
			
			temp = arr[i];
			arr[i] = arr[n+x-i-1];
			arr[n+x-i-1] = temp;
			
		}
		
	}
 
}
