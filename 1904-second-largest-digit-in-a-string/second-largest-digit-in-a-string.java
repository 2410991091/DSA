class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int ascii = (int) ch;

            if(ascii >= 48 && ascii <= 57) {
                int no = ascii - 48;

                if(no > max) {
                    second = max;
                    max = no;
                }
                else if(no < max && no > second) {
                    second = no;
                }
            }
        }

        return second;
    }
}