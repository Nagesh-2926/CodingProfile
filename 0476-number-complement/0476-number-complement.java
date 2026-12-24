class Solution {
    public int findComplement(int n) {
        int need=0;
        int temp=n;
        while(temp!=0){
            need=(need<<1) | 1;
            temp>>=1;
        }
        return n^need;
    }
}