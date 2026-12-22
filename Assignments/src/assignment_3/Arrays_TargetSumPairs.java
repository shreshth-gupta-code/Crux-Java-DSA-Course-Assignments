package assignment_3;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_TargetSumPairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int m = sc.nextInt();
		sumPairs(arr, m);
		sc.close();

	}
	
	static void sumPairs(int[] arr, int m) {
		
		Arrays.sort(arr);
		int i = 0;
		int j = arr.length-1;
		while(i < j) {
			if((arr[i]+arr[j]) > m) {
				j--;
			} else if((arr[i]+arr[j]) < m) {
				i++;
			} else {
				System.out.println(arr[i]+" and "+arr[j]);
				i++;
				j--;
			}
		}
		
	}

}
