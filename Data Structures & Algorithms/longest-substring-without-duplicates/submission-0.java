class Solution {
    public int lengthOfLongestSubstring(String s) {
        int best=0;
        int left=0;
        HashMap<Character,Integer> lastSeen=new HashMap<>();
        for(int right=0;right<s.length();right++){
            Integer previous=lastSeen.put(s.charAt(right),right);
            if(previous!=null){
                left=Math.max(left,previous+1);
            }
            best=Math.max(best,right-left+1);
        }
        return best;
    }
}
