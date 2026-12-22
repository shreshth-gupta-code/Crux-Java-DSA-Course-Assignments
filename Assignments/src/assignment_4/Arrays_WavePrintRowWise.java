package assignment_4;

import java.util.Scanner;

public class Arrays_WavePrintRowWise {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int m = sc.nextInt();
		int n = sc.nextInt();
		int[][] arr = new int[m][n];
		
		for(int i = 0;i < m;i++) {
			
			for(int j = 0;j < n;j++) {
				
				arr[i][j] = sc.nextInt();
				
			}
			
		}
		
		wavePrintRowWise(arr);
		
		sc.close();

	}
	
	static void wavePrintRowWise(int[][] arr) {
		
		int j = 0;
		for(int i = 0;i < arr.length;i++) {
			
			for(int k = 0;k < arr[i].length;k++) {
				
				System.out.print(arr[i][j]+", ");
				if(k < arr[i].length-1) {
					
					if(i % 2 == 0) {
					
						j++;
					
					} else {
					
						j--;
					
					}
					
				}
				
			}
			
		}
		
		System.out.println("END");
		
	}

}
