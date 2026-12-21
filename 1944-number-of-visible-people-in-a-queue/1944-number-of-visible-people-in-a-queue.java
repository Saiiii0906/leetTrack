class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] ans = new int[n];
        Deque<Integer> res = new ArrayDeque<>();

        for(int i=n-1; i>=0; i--){
            int count=0;
            while(!res.isEmpty() && res.peek() < heights[i]){
                res.pop();
                count++;
            }

            if(!res.isEmpty()){
                count++;
            }

            ans[i] = count;
            res.push(heights[i]);
        }

        return ans;
    }
}