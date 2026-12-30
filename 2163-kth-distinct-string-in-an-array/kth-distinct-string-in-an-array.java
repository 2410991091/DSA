class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            String ch=arr[i];
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        String ans="";
        int count=1;
        for(String ch:map.keySet()){
            if(map.get(ch)==1){
                if(count==k){
                    ans+=ch;
                    break;
                    
                }
                else{
                    count++;
                }

            }
        }
        return ans;
    }
}