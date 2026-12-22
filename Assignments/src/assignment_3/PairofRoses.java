package assignment_3;

import java.util.Arrays;
import java.util.Scanner;

public class PairofRoses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int tt = sc.nextInt();
		for(int t = 0;t < tt;t++) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for(int i = 0;i < n;i++) {
				arr[i] = sc.nextInt();
			}
			int b = sc.nextInt();
			rosePair(arr, b);
		}
		sc.close();

	}

	static void rosePair(int[] arr, int b) {

		Arrays.sort(arr);
		int i = 0;
		int fnl = 0;
		int j = arr.length-1;
		while(i < j) {
			if((arr[i]+arr[j]) > b) {
				j--;
			} else if((arr[i]+arr[j]) < b) {
				i++;
			} else {
				fnl = i;
				i++;
				j--;
			}
		}
		System.out.println("Deepak should buy roses whose prices are "+arr[fnl]+" and "+(b-arr[fnl])+".");

	}

}
