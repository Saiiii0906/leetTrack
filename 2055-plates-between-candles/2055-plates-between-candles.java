class Solution {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n= s.length();
        int[] pre = new int[n];
        int[] le = new int[n];
        int[] ri = new int[n];

        int plates =0, la=-1;
        for(int i=0; i<n; i++){
            if(s.charAt(i) == '*'){
                plates++;
            }else{
                la=i;
            }

            pre[i] = plates;
            le[i] = la;
        }

        int next =-1;
        for(int i=n-1; i>=0; i--){
            if(s.charAt(i) == '|'){
                next =i;
            }
            ri[i] = next;
        }

        int[] ans = new int[queries.length];
        for(int q=0; q<queries.length; q++){
            int st = ri[queries[q][0]];
            int ed = le[queries[q][1]];

            if(st != -1 && ed != -1 && st<ed){
                ans[q] = pre[ed] - pre[st];
            }
        }

        return ans;
    }
}