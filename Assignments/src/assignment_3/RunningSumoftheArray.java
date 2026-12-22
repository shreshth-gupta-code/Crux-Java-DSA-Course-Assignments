package assignment_3;

import java.util.Scanner;

public class RunningSumoftheArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int s = 0;
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		for(int i = 0;i < n-1;i++) {
			s += arr[i];
			System.out.print(s+" ");
		}
		s += arr[n-1];
		System.out.print(s);
		sc.close();

	}

}
