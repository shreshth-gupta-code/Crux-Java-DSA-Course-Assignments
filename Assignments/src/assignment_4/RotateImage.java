package assignment_4;

import java.util.Scanner;

public class RotateImage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr = new int[n][n];
		for(int i = 0;i < n;i++) {
			for(int j = 0;j < n;j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		rotatedImg(arr);
		sc.close();

	}
	
	static void rotatedImg(int[][] arr) {
		
		for(int i = arr.length-1;i >= 0;i--) {
			for(int j = 0;j < arr[0].length;j++) {
				System.out.print(arr[j][i]+" ");
			}
			System.out.println();
		}
		
	}

}
