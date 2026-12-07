class Solution {
    public String addBinary(String a, String b) {
        StringBuilder res = new StringBuilder();
        int cay = 0;
        int i = a.length() - 1;
        int j = b.length() - 1;

        while (i >= 0 || j >= 0 || cay == 1) {
            if (i >= 0) {
                cay += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                cay += b.charAt(j--) - '0';
            }
            res.append(cay % 2);
            cay /= 2;
        }
        return res.reverse().toString();
    }
}