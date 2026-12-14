class Solution {
    public String largestOddNumber(String s) {
        int idx = -1;
        for(int i = s.length()-1;i>=0;i--){
            if((s.charAt(i)-'0')%2 == 1){
                idx = i;
                break;
            }

        }

        if(idx == -1) return "";
        return s.substring(0,idx+1);
    }
}