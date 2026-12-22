package assignment_4;

import java.util.Scanner;

public class Arrays_SpiralPrintAnticlockwise {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int m = sc.nextInt();
		int n = sc.nextInt();

		int[][] arr = new int[m][n];

		for (int i = 0; i < m; i++) {

			for (int j = 0; j < n; j++) {

				arr[i][j] = sc.nextInt();

			}

		}

		spiralPrintAnticlockwise(arr);

		sc.close();

	}

	static void spiralPrintAnticlockwise(int[][] arr) {

		int i = 0;
		int j = 0;
		int maxi = arr.length - 1;
		int maxj = arr[0].length - 1;

		int te = arr.length * arr[0].length;
		int ce = 0;

		while (te > ce) {

			for (int k = i; ce < te && k <= maxi; k++) {

				System.out.print(arr[k][j] + ", ");
				ce++;

			}

			j++;

			for (int k = j; ce < te && k <= maxj; k++) {

				System.out.print(arr[maxi][k] + ", ");
				ce++;

			}

			maxi--;

			for (int k = maxi; ce < te && k >= i; k--) {

				System.out.print(arr[k][maxj] + ", ");
				ce++;

			}

			maxj--;

			for (int k = maxj; ce < te && k >= j; k--) {

				System.out.print(arr[i][k] + ", ");
				ce++;

			}

			i++;

		}

		System.out.println("END");

	}

}
