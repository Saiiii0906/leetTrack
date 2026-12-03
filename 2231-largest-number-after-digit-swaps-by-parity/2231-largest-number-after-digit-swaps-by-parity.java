class Solution {
    public int largestInteger(int num) {
        char[] s = String.valueOf(num).toCharArray();
        for(int i=0; i<s.length; i++){
            for(int j=i+1; j<s.length; j++){
                if(s[j]>s[i] && (s[j]-s[i])%2 == 0){
                    char t = s[i];
                    s[i] = s[j];
                    s[j] = t;
                }
            }
        }
        return Integer.parseInt(new String(s));
    }
}