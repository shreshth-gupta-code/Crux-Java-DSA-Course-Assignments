package assignment_1;
import java.util.Scanner;

public class PatternNumberLadder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int star = 1;
		int val = 1;
		while(row <= n) {
			//star
			for(int i = 1;i <= star;i++) {
				System.out.print(val+"\t");
				val++;
			}
			//next line
			row++;
			star++;
			System.out.println();
		}
		sc.close();

	}

}
