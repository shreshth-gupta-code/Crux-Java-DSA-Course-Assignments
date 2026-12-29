package assignment_5;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class FindingCBNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String s = sc.next();
		boolean[] visited = new boolean[n];
		System.out.println(noofCBNumbers(s, visited));
		sc.close();
	}
	
	static HashSet<Long> fixedCBNumbers = new HashSet<>(Arrays.asList(2l, 3l, 5l, 7l, 11l, 13l, 17l, 19l, 23l, 29l));
	
	private static int noofCBNumbers(String s, boolean[] visited) {
		// TODO Auto-generated method stub
		int totalCBnumbers = 0;
		for(int gap = 0; gap < s.length(); gap++) {
			for(int i = 0; i < s.length()-gap; i++) {
				long num = Long.parseLong(s.substring(i, i+gap+1));
				if(isCBnumber(num) && isnotVisited(visited, i, i+gap)) {
					totalCBnumbers++;
					for(int j = i; j <= i+gap; j++) {
						visited[j] = true;
					}
				}
			}
		}
		return totalCBnumbers;
	}

	private static boolean isnotVisited(boolean[] visited, int i, int j) {
		// TODO Auto-generated method stub
		while(i <= j) {
			if(visited[i]) {
				return false;
			}
			i++;
		}
		return true;
	}

	private static boolean isCBnumber(long num) {
		// TODO Auto-generated method stub
		if(num == 1l || num == 0l) {
			return false;
		}
		if(fixedCBNumbers.contains(num)) {
			return true;
		}
		for(long i : fixedCBNumbers) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}

}
