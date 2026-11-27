package Programming_abstraction.Problems;

public class rotateMatrix2 {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};

        int[][] ans = new int[matrix.length][matrix[0].length];
        for(int i =0;i<matrix.length;i++){
            for(int j = i+1;j<matrix[0].length;j++){
                int temp = matrix[j][i];
                matrix[j][i] = matrix[i][j];
                matrix[i][j] = temp;
            }
        }

        for(int j = 0 ;j<matrix[0].length;j++){
            int left = 0;
            int right = matrix[0].length-1;
            while(left<right){
                int temp = matrix[left][j];
                matrix[left][j] = matrix[right][j];
                matrix[right][j] = temp;
                left++;
                right--;
            }
        }
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]);
            }
            System.err.println();
        }
    }
}
