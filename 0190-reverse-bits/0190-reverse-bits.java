class Solution {
    public int reverseBits(int n) {
        int i=0;
        int j=31;
        while(i<=j){
            if((((n >> i) ^ (n >> j)) & 1) != 0) n^=((1<<i) | (1<<j));
            i++;
            j--;
        }
        return n;
    }
}