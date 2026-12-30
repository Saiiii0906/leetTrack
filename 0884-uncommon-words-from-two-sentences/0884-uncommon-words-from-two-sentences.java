class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> res = new HashMap<>();

        for(String word: s1.split(" ")){
            res.put(word, res.getOrDefault(word, 0)+1);
        }

        for(String word: s2.split(" ")){
            res.put(word, res.getOrDefault(word, 0)+1);
        }

        List<String> ans = new ArrayList<>();
        for(Map.Entry<String, Integer> i : res.entrySet()){
            if(i.getValue() == 1){
                ans.add(i.getKey());
            }
        }

        return ans.toArray(new String[0]);
    }
}