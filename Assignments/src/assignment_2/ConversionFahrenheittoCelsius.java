package assignment_2;

import java.util.Scanner;

public class ConversionFahrenheittoCelsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int min = sc.nextInt();
		int max = sc.nextInt();
		int s = sc.nextInt();
		for(int i = min;i <= max;i += s) {
			int c = (int)((i-32)*5/9);
			System.out.println(i+"\t"+c);
		}
		sc.close();

	}

}
