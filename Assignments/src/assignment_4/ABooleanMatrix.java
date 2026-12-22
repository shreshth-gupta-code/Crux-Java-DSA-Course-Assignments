package assignment_4;

import java.util.Scanner;

public class ABooleanMatrix {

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
		
		aBoolMatrixop(arr);
		
		for(int i = 0;i < m;i++) {
			
			for(int j = 0;j < n;j++) {
				
				System.out.print(arr[i][j]+" ");;
				
			}
			
			System.out.println();
			
		}
		
		sc.close();

	}
	
	static void aBoolMatrixop(int[][] arr) {
		
		int m = arr.length;
		int n = arr[0].length;
		
		boolean x = false;
		boolean y = false;
		
		for(int i = 0;i < m;i++) {
			
			for(int j = 0;j < n;j++) {
				
				if(arr[i][j] == 1) {
					
					if(i == 0) {
						
						x = true;
					
					} else if(j == 0) {
						
						y = true;
						
					} else {
					
						arr[i][0] = 1;
						arr[0][j] = 1;
					
					}
					
				}
				
			}
			
		}
		
		for(int i = 1;i < m;i++) {
			
			if(arr[i][0] == 1) {
				
				for(int j = 1;j < n;j++) {
					
					arr[i][j] = 1;
					
				}
				
			}
			
		}
		
		for(int j = 1;j < n;j++) {
			
			if(arr[0][j] == 1) {
				
				for(int i = 1;i < m;i++) {
					
					arr[i][j] = 1;
					
				}
				
			}
			
		}
		
		if(arr[0][0] == 1) {
			
			for(int i = 1;i < m;i++) {
				
				arr[i][0] = 1;
				
			}
			
			for(int j = 1;j < n;j++) {
				
				arr[0][j] = 1;
				
			}
			
		}
		
		if(x) {
			
			for(int j = 0;j < n;j++) {
				
				arr[0][j] = 1;
				
			}
			 
		}
		
		if(y) {
			
			for(int i = 0;i < m;i++) {
				
				arr[i][0] = 1;
				
			}
			
		}

	}

}