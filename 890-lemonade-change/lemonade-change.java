class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n=bills.length;
        int count5=0;
        int count10=0;
        int count20=0;
        for(int i=0;i<n;i++){
            if(bills[i]==5){
                count5++;
            }
            else if(bills[i]==10){
                if(count5>=1){
                    count5--;
                }
                else{
                    return false;
                }
                count10++;
            }
            else{
               
                if(count5>=1 && count10>=1){
                    count5--;
                    count10--;
                }
               else  if(count5>=3){
                    count5-=3;
                }
                else{
                    return false;
                }
                count20++;
            }

        }
        return true;
        
    }
}