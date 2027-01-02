class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second=-1;
        for(char ch:s.toCharArray()){
            int c=ch-'0';
            if(Character.isDigit(ch)){
                if(c>largest){
                    second=largest;
                    largest=c;
                }else if(c<largest && c>second) second=c;
            }
            
        }
        return second;
    }
}