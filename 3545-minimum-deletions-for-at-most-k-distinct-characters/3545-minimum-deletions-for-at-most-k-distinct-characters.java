class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int j = 0;
        int DelCount = 0;
        int count = 0;
        while(j<s.length()){
            freq[s.charAt(j)-'a']++;
            j++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                count++;
            }
        }
        if(count<=k){
            return 0;
        }
        Arrays.sort(freq);
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                DelCount += freq[i];
                freq[i] = 0;
                count--;
            }
            if(count<=k){
                 break;
            }
        }
        return DelCount;
    }
}