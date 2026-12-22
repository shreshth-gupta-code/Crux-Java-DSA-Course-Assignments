package assignment_3;

import java.util.Scanner;

public class Arrays_SelectionSort {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		selectionSort(arr);
 		
		for(int i = 0;i < n;i++) {
			
			System.out.println(arr[i]);
			
		}
		
		sc.close();

	}
	
	public static void selectionSort(int[] arr) {
		
		int mini;
		int temp;
		for(int i = 0;i < arr.length-1;i++) {
			
			mini = smallestEleIndex(arr, i);
			
			if(mini != i) {
			
				temp = arr[mini];
				arr[mini] = arr[i];
				arr[i] = temp;
					
			}
			
		}
		
	}
	
	static int smallestEleIndex(int[] arr, int mini) {
		
		for(int i = mini+1;i < arr.length;i++) {
			
			if(arr[mini] > arr[i]) {
				
				mini = i;
				
			}
			
		}
		
		return mini;
		
	}

}
