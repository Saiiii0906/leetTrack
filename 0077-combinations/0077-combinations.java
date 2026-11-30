class Solution {
    public List<List<Integer>> combine(int n, int k) {
        // int n=nums.length;
        List<List<Integer>> res = new ArrayList<>();
        backTrack(n, k, 1, new int[k], 0, res);
        return res;
    }

    public void backTrack(int n, int k, int start, int[] path, int size, List<List<Integer>> res){
        if(size == k){
            List<Integer> combo = new ArrayList<>();
            for(int val: path){
                combo.add(val);
            }
            res.add(combo);
            return;
        }

        int needed = k-size;
        for(int i=start; i<= n-needed+1; i++){
            path[size] = i;
            backTrack(n, k, i+1, path, size+1, res);
        }
    }
}