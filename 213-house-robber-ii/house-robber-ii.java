class Solution {
public int h(int[] arr,int start,int end){
    int n=end-start+1;
    if(n==1) return arr[start];
    int[] dp=new int[n];
dp[0]=arr[start];
     dp[1]=Math.max(arr[start],arr[start+1]);
    for(int i=2;i<n;i++){
        dp[i]=Math.max(dp[i-1],arr[start+i]+dp[i-2]);
    }

return dp[n-1];
}
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(h(nums,0,n-2),h(nums,1,n-1));
        
    }
}