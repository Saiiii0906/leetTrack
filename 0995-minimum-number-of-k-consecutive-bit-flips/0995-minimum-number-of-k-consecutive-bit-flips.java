class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int flips=0;
        int res =0;
        for(int i=0; i<nums.length; i++){
            if(i>=k && nums[i-k] == -1){
                flips--;
            }

            if(flips % 2 == nums[i]){
                if(i+k > nums.length){
                    return -1;
                }

                nums[i] = -1;
                flips++;
                res++;
            }
        }

        return res;
    }
}