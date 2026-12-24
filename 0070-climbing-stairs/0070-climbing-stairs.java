class Solution {
    public static int stairs(int i, int[] dp){
        if(i == 0 || i == 1) return 1;
        if(dp[i] != -1) return dp[i];
        return dp[i] = stairs(i-1, dp) + stairs(i-2, dp);
    }
    public static int tab_stairs(int n){
        if(n <= 1) return 1;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
        
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        //return stairs(n, dp);
        return tab_stairs(n);
    }
}