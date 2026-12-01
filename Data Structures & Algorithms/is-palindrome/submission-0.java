class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sbf = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sbf.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        StringBuilder sbb = new StringBuilder();
        for(int i = s.length()-1; i>=0; i--){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sbb.append(Character.toLowerCase(s.charAt(i)));
            }
        }

        String s1 = sbf.toString();
        String s2 = sbb.toString();
        if(s1.equals(s2)){
            return true;
        }else{
            return false;
        }

    }
}
