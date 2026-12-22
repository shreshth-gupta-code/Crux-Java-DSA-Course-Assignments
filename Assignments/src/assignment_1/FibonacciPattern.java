package assignment_1;
import java.util.Scanner;

public class FibonacciPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        for(int i = 1;i <= n;i++) {
            for(int j = 1;j <= i;j++) {
                System.out.print(a+"\t");
                b = a+b;
                a = b-a;
            }
            System.out.println();
        }
        sc.close();

	}

}
