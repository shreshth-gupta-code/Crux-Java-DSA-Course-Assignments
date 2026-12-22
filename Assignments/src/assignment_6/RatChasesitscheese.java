package assignment_6;

import java.util.Scanner;

public class RatChasesitscheese {
	
	static boolean path = false;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int m = sc.nextInt();
		sc.nextLine();
		
		char[][] arr = new char[n][m];
		
		String s;
		
		for(int i = 0;i < n;i++) {
			
			s = sc.nextLine();
			
			for(int j = 0;j < m;j++) {
				
				arr[i][j] = s.charAt(j);
				
			}
			
		}
		
		if(arr[0][0] != 'X') {
		
			cheeseMaze(arr, 0, 0);
		
		}
		
		if(!(path)) {
			
			System.out.println("NO PATH FOUND");
			
		}
		
		sc.close();
		
	}
	
	static void cheeseMaze(char[][] arr, int i, int j) {
		
		if(i < 0 || j < 0 || i >= arr.length || j >= arr[0].length) {
			
			return;
			
		}
		
		if(arr[i][j] == 'X' || arr[i][j] == '1') {
			
			return;
			
		}
		
		if(i == arr.length-1 && j == arr[0].length-1) {
			
			path = true;
			
			arr[i][j] = '1';
			
			for(int p = 0;p < arr.length;p++) {
				
				for(int q = 0;q < arr[0].length;q++) {
					
					if(arr[p][q] == '1') {
						
						System.out.print("1 ");
						
					} else {
						
						System.out.print("0 ");
						
					}
					
				}
				
				System.out.println();
				
			}
			
			arr[i][j] = 0;
			
			return;
			
		}
		
		arr[i][j] = '1';
		
		//East
		cheeseMaze(arr, i, j+1);
		
		//South
		cheeseMaze(arr, i+1, j);
		
		//West
		cheeseMaze(arr, i, j-1);
		
		//North
		cheeseMaze(arr, i-1, j);
		
		arr[i][j] = '0';
		
	}

}
