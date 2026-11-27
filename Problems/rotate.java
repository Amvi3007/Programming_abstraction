package Programming_abstraction.Problems;

public class rotate {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int k = 2;
        int n = arr.length;
        int temp[] = new int[n];
        k = k%n;
        for(int i = 0;i<arr.length;i++){
            temp[i] = arr[(i+k)%n];
        }
        for(int i =0;i<temp.length;i++){
            System.out.println(temp[i]);
        }
    }
}
