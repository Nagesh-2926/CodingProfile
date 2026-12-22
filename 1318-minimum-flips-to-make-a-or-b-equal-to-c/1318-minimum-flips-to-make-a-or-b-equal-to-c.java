class Solution {
    public int minFlips(int a, int b, int c) {
        int cnt=0;
        int need=Math.max(a,b);
        int max=Math.max(need,c);
        while(max!=0){
            int x2=a&1;
            int y2=b&1;
            int c2=c&1;
            a>>=1;
            b>>=1;
            c>>=1;
            if((x2 | y2)!=c2){
                if(c2==1) cnt++;
                if(c2==0){
                    if((x2 & y2)==1) cnt+=2;
                    else cnt++;
                }
            }
            max/=2;
        }
        return cnt;
    }
}