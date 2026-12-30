class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> res1 = new HashMap<>();
        Map<String, Integer> res2 = new HashMap<>();

        for(String word: words1){
            res1.put(word, res1.getOrDefault(word, 0)+1);
        }

        for(String word: words2){
            res2.put(word, res2.getOrDefault(word, 0)+1);
        }

        int cnt=0;
        for(String word: words1){
            if(res1.get(word) == 1 && res2.getOrDefault(word, 0) == 1){
                cnt++;
            }
        }

        return cnt;
    }
}