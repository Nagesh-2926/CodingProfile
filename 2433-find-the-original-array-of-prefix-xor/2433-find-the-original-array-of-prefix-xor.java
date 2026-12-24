class Solution {
    public int[] findArray(int[] pre) {
        int n=pre.length;
        int[] res=new int[n];
        res[0]=pre[0];
        for(int i=1;i<n;i++){
            res[i]=pre[i]^pre[i-1];
        }
        return res;
    }
}