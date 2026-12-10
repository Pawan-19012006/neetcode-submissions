class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> q = new Stack<>();
        int val1 = 0;
        int val2 = 0;
        int ans = 0;
        for(String s : tokens){
            if(!s.equals("+") && !s.equals("-") && !s.equals("*") && !s.equals("/")){
                q.push(Integer.parseInt(s));
            }
            else if(s.equals("+")){
                val1 = q.pop();
                val2 = q.pop();
                ans = val2 + val1;
                q.push(ans);
            }
            else if(s.equals("-")){
                val1 = q.pop();
                val2 = q.pop();
                ans = val2 - val1;
                q.push(ans);
            }
            else if(s.equals("*")){
                val1 = q.pop();
                val2 = q.pop();
                ans = val2 * val1;
                q.push(ans);
            }
            else{
                val1 = q.pop();
                val2 = q.pop();
                ans = val2 / val1;
                q.push(ans);
            }
        }
        return q.pop();
    }
}
