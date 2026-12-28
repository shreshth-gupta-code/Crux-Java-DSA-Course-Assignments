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
		
		long tot = 0l;
		
		for(int i = s;i <= e;i++) {
			
			tot += arr[i];
			
		}
		
		if(tot % 2 != 0) {
			
			return 0;
			
		}
		
		long ls = 0l;

	    int pos = s;

	    for(int i = s; i < e;i++) {

	        ls += arr[i];

	        if(ls == tot-ls) {

	            pos = i;
	            break;

	        }

	    }
	    
	    if(ls != tot-ls) {
	    	
	    	return 0;
	    	
	    }

	    int l = arrayGamePoint(arr, s, pos);

	    int r = arrayGamePoint(arr, pos+1, e);

	    return 1 + (l > r ? l : r);
		
	}

}
