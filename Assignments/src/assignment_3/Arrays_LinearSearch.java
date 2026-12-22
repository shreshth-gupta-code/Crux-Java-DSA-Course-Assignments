package assignment_3;

import java.util.Scanner;

public class Arrays_LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int m = sc.nextInt();
		System.out.println(linearSearchFunc(arr, m));
		sc.close();

	}
	
	static int linearSearchFunc(int[] arr, int m) {
		
		for(int i = 0;i < arr.length;i++) {
			if(arr[i] == m) return i;
		}
		return -1;
		
	}

}
