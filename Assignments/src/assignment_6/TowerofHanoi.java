package assignment_6;

import java.util.Scanner;

public class TowerofHanoi {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		towerOfHanoi(n, 'A', 'B', 'C');
		
		sc.close();
		
	}
	
	static void towerOfHanoi(int n, char s, char d, char h) {
		
		if(n == 0) {
			
			return;
			
		}
		
		towerOfHanoi(n-1, s, h, d);
		System.out.println("Moving ring "+n+" from "+s+" to "+d);
		towerOfHanoi(n-1, h, d, s);
		
	}

}
