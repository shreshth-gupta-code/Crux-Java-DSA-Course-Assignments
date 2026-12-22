package assignment_1;
import java.util.Scanner;

public class PatternTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int row = 1;
		int space = n-1;
		int star = 1;
		while(row <= n) {
			//space
			int i = 1;
			while(i <= space) {
				System.out.print("\t");
				i++;
			}
			//star
			int val = row;
			int j = 1;
			while(j <= star) {
				System.out.print(val+"\t");
				if(j <= star/2) {
					val++;
				} else {
					val--;
				}
				j++;
			}
			//next line
			space--;
			star += 2;
			row++;
			System.out.println();
		}
		sc.close();

	}

}
