class Solution {
    public int strStr(String haystack, String needle) {
        int ans=0;
        if(needle.length()>haystack.length()){
            return -1;
        }
        for(int i=0;i<= haystack.length() - needle.length();i++){
            char ch=haystack.charAt(i);
            if(ch==needle.charAt(0)){
                int n=needle.length();
                String sub=haystack.substring(i,i+n);

                if(sub.equals(needle))
                {
                    return i;
                }
            }

        }

return -1;



        
    }
}