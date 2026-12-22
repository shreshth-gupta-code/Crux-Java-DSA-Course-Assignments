package assignment_4;

import java.util.Scanner;

public class BookAllocationProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0) {
			int n = sc.nextInt();
			int nos = sc.nextInt();
			int[] book = new int[n];
			for(int i = 0; i<n;i++) {
				book[i] = sc.nextInt();
			}
			System.out.println(bookAllocation(nos, book));
		}
		sc.close();

	}

	public static int bookAllocation(int nos, int[] book) {
		// TODO Auto-generated method stub
		int lo = 0, hi = 0;
		for(int i = 0; i<book.length;i++) {
			hi+=book[i];
		}
		int page = 0;
		while(lo <= hi) {
			int mid = lo+(hi-lo)/2;
			if(isitPossible(nos, book, mid)) {
				page = mid;
				hi = mid-1;
			} else {
				lo = mid+1;
			}
		}
		return page;
	}

	private static boolean isitPossible(int nos, int[] book, int mid) {
		// TODO Auto-generated method stub
		int rp = 0;
		int s = 1;
		for(int i = 0; i < book.length;) {
			rp += book[i];
			if(rp <= mid) {
				i++;
			} else {
				s++;
				rp = 0;
			}
			if(s > nos) {
				return false;
			}
		}
		return s <= nos;
	}

}
