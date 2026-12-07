class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg=1;
        double sum=0;
        double max=-1;
        for(int i=0;i<k;i++){
            sum+=nums[i];
            avg=sum/k;
            max=avg;


        }

        for(int i=k;i<nums.length;i++){
           sum=sum-nums[i-k]+nums[i];
           avg=sum/k;
           max=Math.max(avg,max);
        }

        return max;
    }
}