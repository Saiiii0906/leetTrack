class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> nums = new ArrayList<>();
        for(int n: arr){
            nums.add(n);
        }

        nums.sort((a,b) -> {
            if(Math.abs(a-x) == Math.abs(b-x)){
                return Integer.compare(a,b);
            }

            return Integer.compare(Math.abs(a-x), Math.abs(b-x));
        });

        List<Integer> ans = new ArrayList<>();
        for(int i=0; i< k; i++){
            ans.add(nums.get(i));
        }
        Collections.sort(ans);
        return ans;
    }
}