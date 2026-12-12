class Solution {
    public long maxProduct(int[] nums) {
        long frist = 0, second =0;
        for(int x : nums){
            long a = Math.abs((long) x);
            if(a>frist){
                second = frist;
                frist = a;
            }else if(a>second){
                second = a;
            }
        }

        long res = frist*second*100000L;
        return res;
    }
}