package assignment_2;

import java.util.Scanner;

public class ChewbaccaandNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		long res = 0;
		long pos = 1;
        long rem = 0;
		while(n > 9) {
			rem = (n%10 < 9 - (n%10)) ? n%10 : 9 - (n%10);
			res += rem*pos;
			pos *= 10;
			n /= 10;
		}
        rem = n%10;
        if(rem == 9 || rem <= 4) {
            res += rem*pos;
        } else {
            res += (9-rem)*pos;
        }
		System.out.println(res);
		sc.close();
    }
}