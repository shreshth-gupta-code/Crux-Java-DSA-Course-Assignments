package assignment_1;
import java.util.Scanner;

public class MirrorStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int space = n/2;
		int star = 1;
		while(row <= n) {
			//space
			int i = 1;
			while(i <= space) {
				System.out.print("  ");
				i++;
			}
			//star
			int j = 1;
			while(j <= star) {
				System.out.print("* ");
				j++;
			}
			//mirror
			if(row <= n/2) {
				space--;
				star += 2;
			} else {
				space++;
				star -= 2;
			}
			//net line
			row++;
			System.out.println();
		}
		sc.close();

	}

}
