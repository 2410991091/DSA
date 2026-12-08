class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int n=nums.length;
        boolean flag=false;
        for(int i=0;i<n;i++){

            if(set.contains(nums[i])){
                flag=true;
            }

            set.add(nums[i]);

        }
        return flag;
    }
}