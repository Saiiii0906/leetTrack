class Solution {
    public int pivotInteger(int n) {
        int total = n*(n+1)/2;
        int r = (int) Math.sqrt(total);

        return (r*r == total) ? r : -1;
    }
}