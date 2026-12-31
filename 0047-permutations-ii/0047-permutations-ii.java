class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
        Arrays.sort(nums);
        helper(nums, ans, sub, check);

        return ans;
    }

    public void helper(int[] nums, List<List<Integer>>ans, List<Integer>sub, boolean[] check){
        if(sub.size() == nums.length){
            ans.add(new ArrayList<>(sub));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(!check[i]){
                check[i] = true;
                sub.add(nums[i]);

                helper(nums,ans,sub,check);

                sub.remove(sub.size()-1);
                check[i] = false;
                while(i<nums.length-1 && nums[i]==nums[i+1]){
                    i++;
                }
            }
        }
    }
}