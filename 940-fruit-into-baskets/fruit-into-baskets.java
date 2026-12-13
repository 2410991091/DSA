class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0;
        int right=0;
        int sum=0;
        int max=0;
        while(right<n){
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            //shrink the window
            while(map.size()>2){
                int x=map.get(fruits[left]);
                  map.put(fruits[left],x-1);
               if(map.get(fruits[left])==0) map.remove(fruits[left]);
              
                left++;
            }

            max=Math.max(max,right-left+1);
            right++;

        }
        return max;
    }
}