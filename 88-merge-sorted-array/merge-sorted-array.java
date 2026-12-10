class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans=new int[n+m];
        int idx=0;
        int i=0,j=0;
        while(i<m && j<n){
            if(nums1[i]<=nums2[j]){
                ans[idx++]=nums1[i++];
            }
            else{
                ans[idx++]=nums2[j++];
            }

        }

       while(i<m){
        ans[idx++]=nums1[i++];
       }

       while(j<n){
        ans[idx++]=nums2[j++];
       }
 for(int k = 0; k < m+n; k++) {
            nums1[k] = ans[k];
        }
    }
}