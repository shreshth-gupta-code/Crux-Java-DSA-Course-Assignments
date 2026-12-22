package assignment_4;

import java.util.Scanner;

public class Arrays_WaveprintColumnWise {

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
		
		wavePrintColumnWise(arr);
		
		sc.close();

	}
	
	static void wavePrintColumnWise(int[][] arr) {
		
		int i = 0;
		for(int j = 0;j < arr[0].length;j++) {
			
			for(int k = 0;k < arr.length;k++) {
				
				System.out.print(arr[i][j]+", ");
				
				if(k < arr.length-1) {
					
					if(j%2 == 0) {
						
						i++;
						
					} else {
						
						i--;
						
					}
					
				}
				
			}
			
		}
		
		System.out.println("END");
		
	}

}
