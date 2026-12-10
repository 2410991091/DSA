class Solution {
    public void rec(int open,int close,String perm,int n,  List<String> ans){
        if(open==n && close==n){
            ans.add(perm);
            return;
        }


        if(open<n ){
            rec(open+1,close,perm+'(',n,ans);

        }
          if(close < open) {
            rec(open, close + 1, perm + ")",n, ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();    
        rec(0,0,"",n,ans);
        return ans;    
    }
}