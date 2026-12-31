class Solution {
    private int count=0;

    public int numSquarefulPerms(int[] nums) {
        Arrays.sort(nums);
        helper(nums, new boolean[nums.length], -1, 0);
        return count;
    }

    public void helper(int[] nums, boolean[] arr, int prev, int len){
        if(len == nums.length){
            count++;
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(arr[i]) continue;

            if(i>0 && nums[i] == nums[i-1] && !arr[i-1]) continue;

            if(len >0 && !isSquare(prev + nums[i])) continue;
            arr[i] = true;
            helper(nums, arr, nums[i], len+1);
            arr[i] = false;
        }
    }

    private boolean isSquare(int x){
        int r = (int)Math.sqrt(x);
        return r*r == x;
    }
}