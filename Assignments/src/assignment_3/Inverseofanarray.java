package assignment_3;

import java.util.Scanner;

public class Inverseofanarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int[] res = inverseArray(arr);
		for(int i = 0;i < n-1;i++) {
			System.out.print(res[i]+" ");
		}
		System.out.println(res[n-1]);
		sc.close();

	}
	
	static int[] inverseArray(int[] arr) {
		
		int n = arr.length;
		int[] res = new int[n];
		for(int i = 0;i < n;i++) {
			res[arr[i]] = i;
		}
		return res;
		
	}

}
