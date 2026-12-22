package assignment_2;

import java.util.*;

public class PrintSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int c = 1;
		int n = 1;
		while(c <= n1) {
			if((3*n + 2)%n2 != 0) {
				System.out.println(3*n + 2);
				c++;
			}
			n++;
		}
		sc.close();

	}

}
