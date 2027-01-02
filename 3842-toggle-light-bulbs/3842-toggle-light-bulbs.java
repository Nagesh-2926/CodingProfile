class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] check=new boolean[101];
        for(int b: bulbs) check[b]=!check[b];
        List<Integer> ans=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(check[i]) ans.add(i);
        }
        return ans;
    }
}