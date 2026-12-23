class Solution {
    public int uniqueLetterString(String s) {
        int pre[] = new int[26];
        int end[] = new int[26];
        Arrays.fill(pre, -1);
        Arrays.fill(end, -1);

        int n = s.length();
        int total =0;

        for(int i=0; i<n; i++){
            int c= s.charAt(i)- 'A';
            total += (end[c]-pre[c]) * (i-end[c]);

            pre[c] = end[c];
            end[c] = i;
        }

        for(int c=0; c<26; c++){
            total += (end[c]-pre[c]) * (n-end[c]);
        }

        return total;
    }
}