package assignment_3;

import java.util.Scanner;

public class Arrays_InsertionSort {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		insertionSort(arr);
		
		for(int i = 0;i < n;i++) {
			
			System.out.print(arr[i]+" ");
			
		}
		
		sc.close();

	}
	
	public static void insertionSort(int[] arr) {
		
		int j;
		int temp;
		for(int i = 1;i < arr.length;i++) {
			j = i-1;
			
			while(j >= 0 && arr[j] > arr[j+1]) {
				
				temp = arr[j];
				arr[j] = arr[j+1];
				arr[j+1] = temp;
				j--;
				
			}
			
		}
		
	}

}
