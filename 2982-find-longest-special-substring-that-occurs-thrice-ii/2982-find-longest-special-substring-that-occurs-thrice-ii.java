class Solution {

    //Best optimal approach use cumulative sum and character matrix


    public int maximumLength(String s) {

        int n = s.length();

        int[][] t = new int[26][n+1];
        int l = 1;
        for(int i = 0;i<n;i++){
            if(i > 0){
                if(s.charAt(i) == s.charAt(i-1)){
                    l++;
                    t[s.charAt(i)-'a'][l]++;

                }
                else{
                    l = 1;
                    t[s.charAt(i)-'a'][l]++;
                }
            }
            else{
                l = 1;
                t[s.charAt(i)-'a'][l]++;
            }
        }

        for(int[] ch : t){
            for(int i = n-1;i>0;i--){
                ch[i] += ch[i+1];
            }
        }

        int max = -1;
        for(int[] ch : t){
            for(int i = 1;i<=n;i++){
                if(ch[i] >= 3){
                    max = Math.max(i,max);
                }
            }
        }

        return max;
    }
}