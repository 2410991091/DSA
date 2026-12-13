class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        String ans="";
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                char prev = s.charAt(i-1);
                int num = ch - '0';

                ans += (char)(prev + num);
                
            }
            else{
                ans+=ch;
            }
        }
        return ans;
        
    }
}