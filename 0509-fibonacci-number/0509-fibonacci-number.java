class Solution {
    public static int fn(int i, int[] dp){
        if(i == 0 || i == 1) return i;
        if(dp[i] != -1) return dp[i];
        return dp[i] = fn(i-1, dp)+fn(i-2, dp);
    }
    public static int tab_fn(int n){
        if(n <= 1) return n;
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        

        for(int i = 2; i <= n; i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public int fib(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        //return fn(n,dp);
        return tab_fn(n);
    }
}