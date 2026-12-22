package assignment_2;

import java.util.*;

public class NthFibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int res = fabo(n);
		System.out.println(res);
		sc.close();

	}
	
	static int fabo(int n) {
		
		if(n == 0) return 0;
		if(n == 1) return 1;
		return fabo(n-1) + fabo(n-2);
		
	}

}
