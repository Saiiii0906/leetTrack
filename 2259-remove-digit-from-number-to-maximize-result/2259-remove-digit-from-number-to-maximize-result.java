class Solution {
    public String removeDigit(String number, char digit) {
        int idx =0, n = number.length();
        for(int i=0; i<n; i++){
            if(number.charAt(i) == digit){
                idx = i;
                if(i<n-1 && digit <number.charAt(i+1)) break;
            }
        }

        number = number.substring(0,idx) + number.substring(idx+1);
        return number;
    }
}