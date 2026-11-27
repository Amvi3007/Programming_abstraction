package Programming_abstraction.Problems;

public class diagonalSum {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};
        int sum1 = 0;
        int sum2 = 0;
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                if(i == j){
                    sum1+=matrix[i][j];
                }
                if(i+j == matrix.length-1){
                    sum2+=matrix[i][j];
                }
            }
        }

        System.out.print(sum1 + " "+sum2);
    }
}
