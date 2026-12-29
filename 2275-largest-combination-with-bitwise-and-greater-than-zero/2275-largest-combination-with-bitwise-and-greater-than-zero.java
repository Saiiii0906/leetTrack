class Solution {
    public int largestCombination(int[] candidates) {
        int resLen =0, currLen=0;

        for(int i=1; i<10000000; i<<=1){
            currLen=0;
            for( int j: candidates){
                if((j&i)>0){
                    currLen++;
                }
            }

            resLen = Math.max(resLen, currLen);
        }

        return resLen;
    }
}