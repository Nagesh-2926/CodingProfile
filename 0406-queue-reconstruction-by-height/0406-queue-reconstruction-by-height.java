class Solution {
    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people,(a,b)->{
            if(a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        int n=people.length;
        int[][] ans=new int[n][2];
        for(int i=0;i<n;i++) ans[i][0]=-1; 
        for(int[] person : people){
            int cnt=person[1];
            for(int i=0;i<n;i++){
                if(ans[i][0]==-1 || ans[i][0]>=person[0]){
                    if(cnt==0 && ans[i][0]==-1){
                        ans[i]=person;
                        break;
                    }
                    cnt--;
                }
            }
        }
        return ans;
    }
}