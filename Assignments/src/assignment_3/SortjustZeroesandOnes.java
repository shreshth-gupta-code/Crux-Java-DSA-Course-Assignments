package assignment_3;

import java.util.Scanner;

public class SortjustZeroesandOnes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int nz = 0;
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
			if(arr[i] == 0) nz++;
		}
		for(int i = 0;i < nz;i++) {
			arr[i] = 0;
		}
		for(int i = nz;i < n;i++) {
			arr[i] = 1;
		}
		for(int i = 0;i < n-1;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.print(arr[n-1]);
		sc.close();

	}

}
