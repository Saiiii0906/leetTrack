class Solution {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1_000_000_007;
        int n= arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        long total = 0;

        for(int i=0; i<=n; i++){
            int curr = (i==n) ? 0: arr[i];
            while(!st.isEmpty() && arr[st.peek()] >= curr){
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();

                long count = (long)(mid - l)*(i - mid);
                total = (total + arr[mid] * count) % MOD;
            }
            st.push(i);
        }

        return (int) total;
    }
}