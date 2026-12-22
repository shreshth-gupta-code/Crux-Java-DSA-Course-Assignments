package assignment_3;

import java.util.Scanner;

public class Arrays_BubbleSort {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0;i < arr.length;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		bubbleSort(arr);
		
		for(int i = 0;i < arr.length;i++) {
			
			System.out.println(arr[i]);
			
		}
		
		sc.close();

	}
	
	public static void bubbleSort(int[] arr) {
		
		int temp;
		
		for(int i = 1;i < arr.length;i++) {
			
			for(int j = 0;j < arr.length-i;j++) {
				
				if(arr[j] > arr[j+1]) {
					
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
				}
				
			}
			
		}
		
	}

}
