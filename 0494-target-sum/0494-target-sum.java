class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return help(nums, 0, 0, target);
    }

    public int help(int[] arr, int level, int sum, int target){
        if(level == arr.length) return sum == target ? 1:0;

        return help(arr, level+1, sum + arr[level], target) + help(arr, level+1, sum - arr[level], target);

    }
}