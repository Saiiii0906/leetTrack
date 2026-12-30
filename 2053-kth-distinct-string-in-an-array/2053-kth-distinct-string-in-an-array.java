class Solution {
    public String kthDistinct(String[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;
            for (String s : arr) {
                if (s.equals(arr[i])) {
                    cnt++;
                }
            }

            if (cnt == 1) {
                if (k == 1) {
                    return arr[i];
                }
                k--;
            }
        }

        return "";
    }
}