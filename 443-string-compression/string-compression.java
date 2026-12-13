
class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int x = 0;
        int i = 0;

        while(i < n) {
            char ch = chars[i];
            int count = 0;

            while(i < n && chars[i] == ch) {
                count++;
                i++;
            }

            chars[x++] = ch;

            if(count > 1) {
                String s = String.valueOf(count);

                for(int j = 0; j < s.length(); j++) {
                    chars[x++] = s.charAt(j);
                }
            }
        }

        return x;
    }
}
