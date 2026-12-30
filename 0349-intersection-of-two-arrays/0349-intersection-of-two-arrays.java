class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> res = new HashSet<>();
        for(int n : nums1){
            res.add(n);
        }

        int[] ans = new int[Math.min(nums1.length, nums2.length)];
        int cnt=0;

        for(int num: nums2){
            if(res.remove(num)){
                ans[cnt++]=num;
            }
        }

        return Arrays.copyOf(ans, cnt);
    }
}