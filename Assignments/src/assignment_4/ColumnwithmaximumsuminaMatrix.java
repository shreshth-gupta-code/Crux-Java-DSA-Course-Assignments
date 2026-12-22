package assignment_4;

import java.util.Scanner;

public class ColumnwithmaximumsuminaMatrix {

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
		maxSumColumn(arr, n);
		sc.close();

	}
	
	static void maxSumColumn(int[][] arr, int n) {
		
		int colsum;
		int maxsum = Integer.MIN_VALUE;
		int maxsindex = 1;
		for(int i = 0;i < n;i++) {
			colsum = 0;
			for(int j = 0;j < n;j++) {
				colsum += arr[j][i];
			}
			if(maxsum < colsum) {
				maxsum = colsum;
				maxsindex = i+1;
			}
		}
		System.out.println(maxsindex+" "+maxsum);
		
	}

}
