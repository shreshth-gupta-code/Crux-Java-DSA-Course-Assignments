package assignment_1;
import java.util.Scanner;

public class PatternMountain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int star = 1;
		int space = 2*n - 3;
		while(row <= n) {
			//star1
			int val = 1;
			for(int i = 1;i <= star;i++) {
				System.out.print(val+"\t");
				val++;
			}
			//space
			for(int i = 1;i <= space;i++) {
				System.out.print("\t");
			}
			//star2
			int i = 1;
			if(star == n) {
				val--;
				i++;
			}
			while(i <= star) {
				val--;
				System.out.print(val+"\t");
				i++;
			}
			//next line
			row++;
			star++;
			space -= 2;
			System.out.println();
		}
		sc.close();

	}

}
