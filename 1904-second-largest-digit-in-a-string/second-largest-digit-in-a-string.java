class Solution {
    public int secondHighest(String s) {
        int max = -1, sec = -1;

        for(int i = 0; i < s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                max = Math.max(max, (s.charAt(i) - '0'));
            }
        }
        for(int i = 0; i < s.length(); i++){
            if(Character.isDigit(s.charAt(i)) && (s.charAt(i) - '0') < max){
                sec = Math.max(sec, (s.charAt(i) - '0'));
            }
        }
        return sec;
    }
}