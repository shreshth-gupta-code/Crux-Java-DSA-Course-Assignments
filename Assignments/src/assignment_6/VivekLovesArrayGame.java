package assignment_6;

import java.util.Scanner;

public class VivekLovesArrayGame {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int tt = sc.nextInt();
		
		for(int t = 0;t < tt;t++) {
			
			int n = sc.nextInt();
			
			int[] arr = new int[n];
			
			for(int i = 0;i < n;i++) {
				
				arr[i] = sc.nextInt();
				
			}
			
			System.out.println(arrayGamePoint(arr, 0, arr.length-1));
			
		}
		
		sc.close();
		
	}
	
	static int arrayGamePoint(int[] arr, int s, int e) {
		
		if(s == e) {
			
			return 0;
			
		}
		
		int tot = 0;
		for(int i = s;i <= e;i++) {
			
			tot += arr[i];
			
		}
		
		int ls = arr[s];
		int rs = arr[e];
		int i = s+1;
		int j = e-1;
		
		while(i <= j) {
			
			if(ls > rs) {
				
				rs += arr[j];
				j--;
				
			} else if(ls < rs) {
				
				ls += arr[i];
				i++;
				
			} else {
				
				ls += arr[i];
				i++;
				rs += arr[j];
				j--;
				
			}
			
		}
		
		if((ls + rs) != tot) {
			
			return 0;
			
		} else if(ls != rs) {
			
			return 0;
			
		} else {
			
			if(i - j == 1) {
				
				ls = arrayGamePoint(arr, s, j);
				rs = arrayGamePoint(arr, i, e);
				
			} else {
				
				if(i - s > e - i) {
					
					ls = arrayGamePoint(arr, s, j-1);
					rs = arrayGamePoint(arr, i, e);
					
				} else {
					
					ls = arrayGamePoint(arr, s, j);
					rs = arrayGamePoint(arr, i+1, e);
					
				}
				
			}
			
			return 1 + (ls > rs? ls:rs);
			
		}
		
	}

}
