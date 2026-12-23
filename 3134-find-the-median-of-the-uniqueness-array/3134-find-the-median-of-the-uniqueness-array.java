class Solution {
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long total = (long) n * (n + 1) / 2;
        long use = (total + 1) / 2;

        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi-lo) / 2;
            if (countMust(nums, mid) >= use) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    public long countMust(int[] nums, int m) {
        int[] freq = new int[100001];
        int l = 0;
        long count = 0;
        int distint = 0;

        for (int r = 0; r < nums.length; r++) {
            if (freq[nums[r]]++ == 0)
                distint++;

            while (distint > m) {
                if (--freq[nums[l]] == 0)
                    distint--;
                    l++;
            }

            count += r - l + 1;
        }

        return count;
    }
}