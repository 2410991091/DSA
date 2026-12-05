class Solution {
    public int[] runningSum(int[] nums) {
        int[] ans=new int[nums.length];
        int sum=0;
        int idx=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            ans[idx++]=sum;

        }
        return ans;
        
    }
}