class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int i = 0;
        int j = 0;
        int count = 0;
        int n = s.length();
        while(j<n){
            if(!set.contains(s.charAt(j))){
                set.add(s.charAt(j));
                count = Math.max(count, j-i+1);
                j++;
            }else{
                set.remove(s.charAt(i));
                i++;
            }
        }
        return count;
        
    }
}
