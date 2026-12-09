class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean canReplace[][] = new boolean[128][128];
        for(char[] pair: mappings){
            canReplace[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();


        for(int i=0; i+m<=n; i++){
            boolean match = true;
            for(int j=0; j<m; j++){
                char fromSub = sub.charAt(j);
                char fromS = s.charAt(i+j);
                if(fromSub != fromS && !canReplace[fromSub][fromS]){
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }

        return false;
    }
}