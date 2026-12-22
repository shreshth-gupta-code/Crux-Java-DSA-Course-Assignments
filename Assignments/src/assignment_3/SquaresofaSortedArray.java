package assignment_3;

import java.util.Scanner;

public class SquaresofaSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int[] ssa = sqrSortedArray(arr);
		for(int i = 0;i < n-1;i++) {
			System.out.print(ssa[i]+" ");
		}
		System.out.println(ssa[n-1]);
		sc.close();

	}
	
	static int[] sqrSortedArray(int[] arr) {
		
		int n = arr.length;
		int[] ssa = new int[n];
		int mid = 0;
		int j, k;
		int c = 1;
		for(int i = 0;i < n;i++) {
			if((arr[mid]*arr[mid]) > (arr[i]*arr[i])) {
				mid = i;
			}
		}
		j = mid-1;
		k = mid+1;
		ssa[0] = arr[mid]*arr[mid];
		while(j >= 0 || k < n) {
			if(j < 0) {
				ssa[c] = arr[k]*arr[k];
				c++;
				k++;
			} else if(k >= n) {
				ssa[c] = arr[j]*arr[j];
				c++;
				j--;
			} else {
				if((arr[j]*arr[j]) > (arr[k]*arr[k])) {
					ssa[c] = arr[k]*arr[k];
					k++;
				} else {
					ssa[c] = arr[j]*arr[j];
					j--;
				}
				c++;
			}
		}
		return ssa;
		
 	}

}
