class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int n =nums.length;
        int total = 1 << n;
        int[] orOf = new int[total];
        int maxOr = 0;
        int count=0;

        for(int i=1; i<total; i++){
            int low = i & -i;
            int j = Integer.numberOfTrailingZeros(low);
            orOf[i] = orOf[i ^ low] | nums[j]; 

            if(orOf[i] > maxOr){
                maxOr = orOf[i];
                count=1;
            }else if(orOf[i] == maxOr){
                count++;
            }
        }

        return count;
    }
}