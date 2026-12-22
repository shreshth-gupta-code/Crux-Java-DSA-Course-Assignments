package assignment_2;

import java.util.*;

public class Checkprime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int f = 0;
		for(int i = 2;i <= n;i++) {
			if(n%i == 0) f++;
		}
		System.out.println(f == 1?"Prime":"Not Prime");
		sc.close();

	}

}
