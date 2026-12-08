class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        Map<Character,Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                if(st.isEmpty() || st.peek()!=map.get(ch)){
                    return false;
                }
                st.pop();
            }else{
                st.push(ch);
            }
        }
        return st.isEmpty();
    }
}
