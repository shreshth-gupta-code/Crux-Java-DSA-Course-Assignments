package assignment_1;
import java.util.Scanner;

public class PatternDoubleSidedArrow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int space1 = n-1;
		int star = 1;
		int space2 = -1;
		while(row <= n) {
			//space1
			for(int i = 1;i <= space1;i++) {
				System.out.print("  ");
			}
			//star1
			int val = star;
			for(int i = 1;i <= star;i++) {
				System.out.print(val+" ");
				val--;
			}
			//space2
			for(int i = 1;i <= space2;i++) {
				System.out.print("  ");
			}
			//star2
			for(int i = 1;i <= star;i++) {
				if(star == 1) {
					continue;
				}
				val++;
				System.out.print(val+" ");
			}
			//mirror
			if(row <= n/2) {
				space1 -= 2;
				star++;
				space2 += 2;
			} else {
				space1 += 2;
				star--;
				space2 -= 2;
			}
			//next line
			row++;
			System.out.println();
		}
		sc.close();

	}

}
