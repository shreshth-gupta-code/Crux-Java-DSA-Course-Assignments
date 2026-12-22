package assignment_4;

import java.util.Scanner;

public class PaintersPartitionProblem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int k = sc.nextInt();

		int n = sc.nextInt();

		int[] b = new int[n];

		for (int i = 0; i < n; i++) {

			b[i] = sc.nextInt();

		}

		System.out.println(minTimeReq(k, b));

		sc.close();

	}

	static int minTimeReq(int k, int[] b) {

		int n = b.length;
		int time;

		if (n <= k) {

			time = b[0];
			for (int i = 1; i < n; i++) {

				if (time < b[i]) {

					time = b[i];

				}

			}

		} else {

			int twork = 0;
			for (int i = 0; i < n; i++) {

				twork += b[i];

			}

			int l = twork / k;

			int[] work = new int[k];

			int wp = 0;

			for (int i = 0; i < n; i++) {

				work[wp] += b[i];

				if (work[wp] > l && wp < k - 1) {

					if ((work[wp] - l) > (l - (work[wp] - b[i]))) {

						work[wp] = work[wp] - b[i];
						wp++;
						work[wp] = b[i];

					} else {

						wp++;

					}

				}

			}

			time = work[0];
			for (int i = 1; i < k; i++) {

				if (time < work[i]) {

					time = work[i];

				}

			}

		}

		return time;

	}

}
