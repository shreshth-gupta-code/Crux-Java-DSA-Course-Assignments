package assignment_1;
import java.util.Scanner;

public class HollowRhombusPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int space = n-1;
        int star = n;
        int row = 1;
        while(row <= n) {
            //space
            int i = 1;
            while(i <= space) {
                System.out.print(" ");
                i++;
            }
            //star
            int j = 1;
            while(j <= star) {
                if(j == 1 || j == n || row == 1 || row == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                j++;
            }
            //next line
            row++;
            space--;
            System.out.println();
        }
        sc.close();

	}

}
