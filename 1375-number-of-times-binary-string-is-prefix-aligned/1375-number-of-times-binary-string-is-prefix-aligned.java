class Solution {
    public int numTimesAllBlue(int[] flips) {
        int val=0, maximum=0;
        for(int i=0; i<flips.length; i++){
            maximum = Math.max(maximum, flips[i]);
            if(maximum == i+1){
                val++;
            }
        }
        return val;
    }
}