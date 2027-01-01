class Solution {
    public int findClosestNumber(int[] nums) {
        Arrays.sort(nums);
        int close = nums[0];

        for(int n : nums){
            if(Math.abs(n) < Math.abs(close)){
                close = n;
            }else if(Math.abs(n) == Math.abs(close) && n > close){
                close = n;
            }
        }
        return close;
    }
}