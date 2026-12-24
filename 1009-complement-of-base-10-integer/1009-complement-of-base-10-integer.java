class Solution {
    public int bitwiseComplement(int n) {
        int need=0;
        int temp=n;
        if(n==0) n=1;
        while(temp!=0){
            need=(need<<1) | 1;
            temp>>=1;
        }
        return n^need;
    }
}