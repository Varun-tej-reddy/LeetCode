class Solution {
    public static int house(int i, int[] nums, int[] dp){
        if(i == 0) return nums[0];
        if(i == 1) return Math.max(nums[0], nums[1]);
        
        if(dp[i] != -1)return dp[i];

        int left = nums[i] + house(i-2,nums,dp);
        int right = house(i-1,nums,dp);

        return dp[i] = Math.max(left,right);
    }
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return house(nums.length-1,nums,dp);
    }
}