class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int maxfreq = 0;
        int longest = 0;
        int i = 0;
        int j = 0;
        while(j<s.length()){
           char ch = s.charAt(j);
           map.put(ch, map.getOrDefault(ch, 0)+1);
           maxfreq = Math.max(maxfreq, map.get(ch));
           while((j-i+1)-maxfreq > k){
            char remove = s.charAt(i);
            map.put(remove, map.get(remove)-1);
            i++;
           }
           longest = Math.max(longest, j-i+1);
           j++;
        }
        return longest;
    }
}
