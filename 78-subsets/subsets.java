class Solution {
    public void rec(int idx,int[] arr, List<Integer> ds,List<List<Integer>> ans){
        //base case
        if(idx==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }

        //logic
        ds.add(arr[idx]);
        rec(idx+1,arr,ds,ans);
        ds.remove(ds.size()-1);
           rec(idx+1,arr,ds,ans);





    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        rec(0,nums,ds,ans);
        return ans;

    }
}