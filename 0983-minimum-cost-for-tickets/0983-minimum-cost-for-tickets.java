class Solution {
    public static int cost(int i, int[] days, int[] costs, int[] dp){

        if(i >= days.length) return 0;

        if(dp[i] != -1) return dp[i];

        int day = costs[0] + cost(i+1,days,costs,dp);

        int j = i;
        while(j < days.length && days[j] < days[i] + 7) j++;

        int week = costs[1] + cost(j,days,costs,dp);

        j = i;
        while(j < days.length && days[j] < days[i]+30) j++;

        int month = costs[2] + cost(j,days,costs,dp);

        return dp[i] = Math.min(day, Math.min(week,month));
    }
    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[days.length];
        Arrays.fill(dp, -1);
        return cost(0,days,costs,dp);
    }
}