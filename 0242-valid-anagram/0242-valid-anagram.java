class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int[] freqS = new int[26];
        int[] freqT = new int[26];

        for(int i = 0;i<s.length();i++){
            char char_in_s = s.charAt(i);
            char char_in_t = t.charAt(i);

            freqS[char_in_s-'a']++;
            freqT[char_in_t-'a']++;

        }

        for(int i = 0;i<26;i++){
            if(freqS[i] != freqT[i]){
                return false;
            }
        }

        return true;


    }
}