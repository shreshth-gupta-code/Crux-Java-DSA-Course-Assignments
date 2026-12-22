package assignment_2;

import java.util.Scanner;

public class ReplaceThemAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		long res = 0;
		long pos = 1;
        if(n == 0) {
            res = 5;
        } else {
		    while(n > 0) {
		      long rem = n%10;
		    	if(rem == 0) {
		    		res += 5*pos;
		    	} else {
		    		res += rem*pos;
		    	}
		    	n /= 10;
		    	pos *= 10;
		    }
        }
        System.out.println(res);
		sc.close();

	}

}
