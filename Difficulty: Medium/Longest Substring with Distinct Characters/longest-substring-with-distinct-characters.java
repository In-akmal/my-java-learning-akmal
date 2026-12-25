class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        HashMap<Character, Integer> lt = new HashMap<>();
        int left=0;
        int maxlen=0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            
            if(lt.containsKey(ch)){
                left=Math.max(left, lt.get(ch)+1);
            }
            lt.put(ch,i);
            maxlen =Math.max(maxlen, i-left+1);
        }
        return maxlen;
    }
}