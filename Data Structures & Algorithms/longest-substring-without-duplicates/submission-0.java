class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int i = 0;
        int j = 0;
        int count = 0;
        while(j<s.length()){
            if(!map.containsKey(s.charAt(j))){
                map.put(s.charAt(j), j);
                j++;
            }else{
                i = Math.max(i, map.get(s.charAt(j)) + 1);
                map.put(s.charAt(j),j);
                j++;
            }
            count = Math.max(count, j-i);
        }
        return count;
    }
}
