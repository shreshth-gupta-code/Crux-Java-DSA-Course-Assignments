package assignment_6;

import java.util.Scanner;

public class Mazepath_DCountPrintwithoutDigonal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		System.out.println("\n"+mzpathCountPrintwoD(n1, n2, 0, 0, ""));
		
		sc.close();
		
	}
	
	static int mzpathCountPrintwoD(int n1, int n2, int i, int j, String s) {
		
		if(i == n1) {
			
			return 0;
			
		}
		
		if(j == n2) {
			
			return 0;
			
		}
		
		if(i == n1-1 && j == n2-1) {
			
			System.out.print(s+" ");
			return 1; 
			
		}
		
		return mzpathCountPrintwoD(n1, n2, i+1, j, s+"V") + mzpathCountPrintwoD(n1, n2, i, j+1, s+"H");
		
	}

}
