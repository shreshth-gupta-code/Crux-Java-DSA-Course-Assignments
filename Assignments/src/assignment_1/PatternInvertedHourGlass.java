package assignment_1;
import java.util.*;

public class PatternInvertedHourGlass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int star = 1;
		int space = 2*n - 1;
		while(row <= (2*n + 1)) {
			//star1
			int val = n;
			for(int i = 1;i <= star;i++) {
				System.out.print(val+" ");
				val--;
			}
			//space
			for(int i = 1;i <= space;i++) {
				System.out.print("  ");
			}
			//star2
			int i = 1;
			if(star > n) {
				val++;
				i++;
			}
			while(i <= star) {
				val++;
				System.out.print(val+" ");
				i++;
			}
			//mirror
			if(row <= n) {
				star++;
				space -= 2;
			} else {
				star--;
				space += 2;
			}
			//next line
			row++;
			System.out.println();
		}
		sc.close();

	}

}
