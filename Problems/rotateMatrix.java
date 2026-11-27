package Programming_abstraction.Problems;
import java.util.*;

public class rotateMatrix {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};


        
        for(int i = 0;i<matrix.length;i++){
            for(int j = i+1;j<matrix[0].length;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for(int i =0;i<matrix.length;i++){
            int left = 0;
            int right = matrix[0].length-1;
            while(left<right){
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }

        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }
}
