package assignment_1;
import java.util.Scanner;

public class PatternMagic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int row = 1;
        int star = n;
        int space = -1;
        while(row <= (2*n - 1)) {
            //star
            int i = 1;
            while(i <= star) {
                System.out.print("*");
                i++;
            }
            //space
            int j = 1;
            while(j <= space) {
                System.out.print(" ");
                j++;
            }
            //star
            int k = 1;
            if(star == n) {
                k++;
            }
            while(k <= star) {
                System.out.print("*");
                k++;
            }
            //mirror
            if(row < n) {
                star--;
                space += 2;
            } else {
                star++;
                space -= 2;
            }
            //next line
            row++;
            System.out.println();
        }
        sc.close();

	}

}
