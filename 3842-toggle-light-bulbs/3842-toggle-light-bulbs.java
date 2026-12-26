class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> res = new HashSet<>();
        for(int x : bulbs){
            if(!res.remove(x)){
                res.add(x);
            }
        }

        List<Integer> ans = new ArrayList<>(res);
        Collections.sort(ans);
        return ans;
    }
}