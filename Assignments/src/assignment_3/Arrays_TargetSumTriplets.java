package assignment_3;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_TargetSumTriplets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int m = sc.nextInt();
		sumTriplet(arr, m);
		sc.close();

	}
	
	static void sumTriplet(int[] arr, int m) {
		
		Arrays.sort(arr);
		int j, k;
		for(int i = 0;i < arr.length-3;i++) {
			j = i+1;
			k = arr.length-1;
			while(j < k) {
				if((arr[j]+arr[k]) > (m-arr[i])) {
					k--;
				} else if((arr[j]+arr[k]) < (m-arr[i])) {
					j++;
				} else {
					System.out.println(arr[i]+", "+arr[j]+" and "+arr[k]);
					j++;
					k--;
				}
			}
		}
		
	}

}
