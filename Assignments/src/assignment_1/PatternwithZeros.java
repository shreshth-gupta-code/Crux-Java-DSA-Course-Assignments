package assignment_1;
import java.util.Scanner;

public class PatternwithZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int star = 1;
		while(row <= n) {
			//star
			for(int i = 1;i <= star;i++) {
				if(i == 1 || i == star) {
					System.out.print(star+"\t");
				} else {
					System.out.print("0\t");
				}
			}
			//next line
			row++;
			star++;
			System.out.println();
		}
		sc.close();

	}

}
