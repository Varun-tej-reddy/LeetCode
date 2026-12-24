class Solution {
    public static int jump(int i, int n, int[] cost, int[] dp){
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];

        int l = cost[i] + jump(i+1, n, cost, dp);
        int r = cost[i] + jump(i+2, n, cost, dp);

        return dp[i] = Math.min(l,r);
    }
    public static int tab_jump(int[] cost){
        int n = cost.length;
        //if(n == 2) return Math.min(cost[0], cost[1]);
        int[] dp = new int[cost.length];
        dp[0] = cost[0];
        dp[1] = cost[1];

        for(int i = 2; i < n; i++){
            dp[i] = cost[i] + Math.min(dp[i-1], dp[i-2]);
        }
        return Math.min(dp[n-1], dp[n-2]);
    }

    public static int space_jump(int[] cost){
        int a = cost[0];
        int b = cost[1];
        int n = cost.length;
        for(int i = 2; i < n; i++){
            int c = cost[i] + Math.min(a,b);
            a = b;
            b = c;
        }
        return Math.min(a,b);
    }

    public int minCostClimbingStairs(int[] cost) {
        //int[] dp = new int[cost.length];
        //Arrays.fill(dp, -1);
        //return Math.min(jump(0,cost.length,cost,dp),jump(1,cost.length,cost,dp));
        //return tab_jump(cost);
        return space_jump(cost);

    }
}