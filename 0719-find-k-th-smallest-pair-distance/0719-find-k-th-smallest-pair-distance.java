class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int l=0, r=nums[n-1] - nums[0];

        while(l<r){
            int mid = l+(r-l)/2;
            if(pairs(nums,mid) < k){
                l=mid + 1;
            }else{
                r=mid;
            }
        }

        return l;
    }

    public int pairs(int[] nums, int maxDist){
        int count=0, j=0;
        for(int i=0; i<nums.length; i++){
            while( j< nums.length && nums[j] - nums[i] <= maxDist){
                ++j;
                count += j-i-1;
            }
        }
        return count;
    }
}