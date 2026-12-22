package assignment_1;
import java.util.Scanner;

public class PatternHourGlass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int star = 2*n + 1;
		int space = 0;
		while(row <= (2*n + 1)) {
			//space
			for(int i = 1;i <= space;i++) {
				System.out.print("  ");
			}
			//star
			int val = n-space;
			for(int i = 1;i <= star;i++) {
				System.out.print(val+" ");
				if(i <= star/2) {
					val--;
				} else {
					val++;
				}
			}
			//mirror
			if(row <= n) {
				star -= 2;
				space++;
			} else {
				star += 2;
				space--;
			}
			//next line
			row++;
			System.out.println();
		}
		sc.close();

	}

}
