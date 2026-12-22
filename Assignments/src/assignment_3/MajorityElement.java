package assignment_3;

import java.util.Scanner;

public class MajorityElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0;i < n;i++) {
			arr[i] = sc.nextInt();
		}
		int maj = arr[0];
		int c = 1;
		for(int i = 1;i < n;i++) {
			if(arr[i] == maj) {
				c++;
			} else {
				c--;
				if(c == 0) {
					maj = arr[i];
					c = 1;
				}
			}
		}
		System.out.println(maj);
		sc.close();

	}

}
