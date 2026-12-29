class Solution {
    public String removeOuterParentheses(String s) {
        int count = 0;
        String s2 = "";
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                count++;
                if(count > 1) s2 += s.charAt(i);
            }
            else if(s.charAt(i) == ')'){
                count--;
                if(count > 0) s2 += s.charAt(i);
            }
        }
        return s2;
    }
}