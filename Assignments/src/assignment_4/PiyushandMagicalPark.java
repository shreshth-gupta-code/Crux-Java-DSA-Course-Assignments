package assignment_4;

import java.util.Scanner;

public class PiyushandMagicalPark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int k = sc.nextInt();
		int s = sc.nextInt();
		String p;
		char[][] mp = new char[n][m];
		sc.nextLine();
		for(int i = 0;i < n;i++) {
			p = sc.nextLine();
			for(int j = 0;j < m;j++) {
				mp[i][j] = p.charAt(j*2);
			}
		}
		s = magicalParkPath(s, mp, k);
		if(s >= k) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
		System.out.println(s);
		sc.close();

	}
	
	static int magicalParkPath(int s, char[][] mp, int k) {
		
		for(int i = 0;i < mp.length;i++) {
			for(int j = 0;j < mp[i].length;j++) {
				if(s < k) {
					return s;
				}
				if(j < mp[i].length-1) {
					s--;
				}
				if(mp[i][j] == '.') {
					s -= 2;
				} else if(mp[i][j] == '*') {
					s += 5;
				} else if(mp[i][j] == '#') {
					s++;
					j = mp[i].length;
				}
			}
		}
		return s;
		
	}

}