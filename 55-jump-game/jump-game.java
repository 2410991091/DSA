

class Solution {
    public boolean canJump(int[] nums) {

        int n = nums.length;

        int[] dp = new int[n];

        dp[0] = 1;

        for(int i = 0; i < n; i++) {

            if(dp[i] == 1) {

                for(int j = 1; j <= nums[i]; j++) {

                    if(i + j < n) {
                        dp[i+j] = 1;
                    }
                }
            }
        }

        return dp[n-1] == 1;
    }
}