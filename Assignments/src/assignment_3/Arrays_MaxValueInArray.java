package assignment_3;

import java.util.Scanner;

public class Arrays_MaxValueInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		int maxele = 0;
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
			if(i == 0) maxele = arr[i];
			else maxele = Math.max(maxele, arr[i]);
		}
		System.out.println(maxele);
		sc.close();

	}

}
