class Solution {
    public int singleNumber(int[] nums){
        int res=0;
        for(int bit=0;bit<32;bit++){
            int cnt=0;
            for(int num : nums){
                if(((num >> bit) & 1) == 1) cnt++;
            }
            if(cnt % 3 != 0) res |= (1 << bit);

        }

        return res;
    }
}