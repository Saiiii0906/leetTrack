class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        List<List<Integer>> res = new ArrayList<>();
        backTrack(nums, new boolean[nums.length], new int[nums.length], 0, res);
        return res;
    }

    public void backTrack(int[] nums, boolean[] used, int[] path, int depth, List<List<Integer>> res){
        if(depth == nums.length){
            List<Integer> permu = new ArrayList<>();
            for(int val: path){
                permu.add(val);
            }
            res.add(permu);
        }

        for(int i=0; i<nums.length; i++){
            if(used[i]) continue;
            used[i] = true;
            path[depth] = nums[i];
            backTrack(nums, used, path, depth+1, res);
            used[i] = false;
        }
    }
}