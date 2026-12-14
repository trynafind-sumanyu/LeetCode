class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for(int i = 0;i< s.length();i++){
            char char_in_s = s.charAt(i);
            char char_in_t = t.charAt(i);

            if(mapS[char_in_s] != mapT[char_in_t]){
                return false;
            }

            mapS[char_in_s] = i+1;
            mapT[char_in_t] = i+1;

        }
        
        return true;

    }
}