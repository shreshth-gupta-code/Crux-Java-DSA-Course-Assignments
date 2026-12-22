package assignment_4;

import java.util.Scanner;

public class MatrixSearch {

	public static void main(String args[]) {
       
		Scanner scn=new Scanner(System.in);
		
		int m = scn.nextInt();
		int n = scn.nextInt();
		
		int[][] arr=new int[m][n];
		
		for (int i=0; i<m; i++){
			
			for(int j=0; j<n; j++){
			
				arr[i][j]=scn.nextInt();
		
			}
        
		}
        
		int k = scn.nextInt();
        
        System.out.print(searchMatrix(arr, k));
        
        scn.close();
        
   }
	
   public static int searchMatrix(int[][] matrix, int target) {
       
	   int m = matrix.length;
	   int n = matrix[0].length-1;
	   int i = 0;
	   
	   while(i < m && n >= 0) {
		   
		   if(target == matrix[i][n]) {
			   
			   return 1;
			   
		   } else if(target > matrix[i][n]) {
			   
			   i++;
			   
		   } else {
			   
			   n--;
			   
		   }
		   
	   }
	   
	   return 0;
	   
   }
   
}