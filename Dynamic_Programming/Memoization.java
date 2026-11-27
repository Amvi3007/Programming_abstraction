package Programming_abstraction.Dynamic_Programming;
import java.util.*;

public class Memoization {
    public static int ClimbStairs(int n){
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return solve(dp,n);
    }

    public static int solve(int[] dp,int n){
        if(n<=1)return 1;
        if(dp[n]!=-1)return n;
        dp[n] = solve(dp, n-1)+solve(dp, n-2);
        return dp[n];
    }
    public static void main(String[] args) {
        System.out.print(ClimbStairs(5));
    }
}
