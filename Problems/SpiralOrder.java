package Programming_abstraction.Problems;

public class SpiralOrder {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};
        
        int count = matrix.length*matrix.length;
        int left = 0;
        int right = matrix.length-1;
        int top = 0;
        int bottom = matrix.length-1;
        while(count>0){
            for(int i = left;i<=right;i++){
                System.out.print(matrix[left][i]+" ");
                count--;
            }
            top++;
            for(int i = top ; i<=bottom;i++){
                System.out.print(matrix[i][right]+" ");
                count--;
            }
            right--;
            if(top<=bottom){
                for(int i = right;i>=left;i--){
                    System.out.print(matrix[bottom][i]+" ");
                    count--;
                }
                bottom--;
            }
            if(left<=right){
                for(int i = bottom;i>=top;i--){
                    System.out.print(matrix[i][left]+" ");
                    count--;
                }

                left++;
            }
        }
    }
}
