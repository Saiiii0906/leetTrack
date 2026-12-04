class Solution {
    public int[] transformArray(int[] nums) {
        int n=nums.length-1, i=0;
        while(i<n+1){
            if(nums[i] % 2 == 1 && nums[n]%2 == 0){
                int t = nums[i];
                nums[i] = nums[n];
                nums[n] = t;
            }

            if(nums[i] % 2 == 0){
                nums[i] = 0;
                i++;
            }

            if(nums[n] % 2 == 1){
                nums[n] = 1;
                n--;
            }
        }

        return nums;
    }
}