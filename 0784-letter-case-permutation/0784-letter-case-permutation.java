class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> res = new ArrayList<>();
        helper(s.toCharArray(), 0, res);
        return res;
    }

    public void helper(char[] a, int idx, List<String> res){

        if(idx == a.length){
            res.add(new String(a));
            return;
        }

        if(Character.isDigit(a[idx])){
            helper(a, idx+1, res);
            return;
        }

        a[idx] = Character.toLowerCase(a[idx]);
        helper(a, idx+1, res);

        a[idx] = Character.toUpperCase(a[idx]);
        helper(a, idx+1, res);
        
    }
}