class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=0;
    
        int maxlen=0;
        int count=0;
        while(right<n){
            if(nums[right]==1){
                count++;
                

            }
            else{
                count=0;
            }


    maxlen=Math.max(maxlen,count);
    right++;
        }
        return maxlen;
    }
}