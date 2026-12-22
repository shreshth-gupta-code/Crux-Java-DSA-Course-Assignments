package assignment_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Subset_problemRecursion {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0;i < n;i++) {
			
			arr[i] = sc.nextInt();
			
		}
		
		int t = sc.nextInt();
		
		List<Integer> l = new ArrayList<>();
		
		int ns = subset(arr, l, t, 0);
		
		System.out.println("\n"+ns);
		
		sc.close();
		
	}
	
	static int subset(int[] arr, List<Integer> l, int t, int idx) {
		
		if(t == 0) {
			
			for(int i = 0;i < l.size();i++) {
				
				System.out.print(l.get(i)+" ");
				
			}
			
			System.out.print(" ");
			
			return 1;
			
		}
		
		if(t < 0 || idx == arr.length) {
			
			return 0; 
			
		}
		
		l.add(arr[idx]);
		
		int inc = subset(arr, l, t-arr[idx], idx+1);
		
		l.remove(l.size()-1);
		
		int notinc = subset(arr, l, t, idx+1);
		
		
		return notinc + inc;
		
		
	}

}
