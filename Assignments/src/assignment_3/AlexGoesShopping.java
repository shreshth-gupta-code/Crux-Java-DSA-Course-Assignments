package assignment_3;

import java.util.Scanner;

public class AlexGoesShopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] units = new int[n];
		for(int i = 0;i < n;i++) {
			units[i] = sc.nextInt();
		}
		int m = sc.nextInt();
		for(int i = 0;i < m;i++) {
			int unit = sc.nextInt();
			int pq = sc.nextInt();
			queryCheck(units, unit, pq);
		}
		sc.close();

	}

	static void queryCheck(int[] units, int unit, int pq) {

		int cq = 0;
		for(int i = 0;i < units.length;i++) {
			if(unit%units[i] == 0) {
				cq++;
			}
		}
		System.out.println(pq <= cq? "Yes":"No");

	}

}
