class Solution {
    Boolean[][][] dp;
    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[41][41][1999];

        

        return helper(0,0,0,s1,s2);
    }

    private boolean helper(int i, int j, int diff, String s1, String s2){

        if(i == s1.length() && j == s2.length()){
            return diff == 0;
        }

        if(dp[i][j][diff+999] != null){
            return dp[i][j][diff+999];
        }

        //Case : digit in s1
        if(i < s1.length() && Character.isDigit(s1.charAt(i))){
            int num = 0;

            for(int k = i; k < s1.length() && k < i+3 && Character.isDigit(s1.charAt(k)) ;k++){
                num = (num*10)+(s1.charAt(k)-'0');
                if(helper(k+1,j,diff+num,s1,s2)){
                    return dp[i][j][diff+999] = true;
                }
            }
        }


        //Case : digit in s2
        if(j < s2.length() && Character.isDigit(s2.charAt(j))){
            int num = 0;

            for(int k = j; k < s2.length() && k < j+3 && Character.isDigit(s2.charAt(k)) ;k++){
                num = (num*10)+(s2.charAt(k)-'0');
                if(helper(i,k+1,diff-num,s1,s2)){
                    return dp[i][j][diff+999] = true;
                }
            }
        }

        //Case if s1 has extra character

        if(diff > 0 && j < s2.length() && Character.isAlphabetic(s2.charAt(j))){
            if(helper(i,j+1,diff-1,s1,s2)){
                return dp[i][j][diff+999] = true;
            }
        }

        //Case if s1 have unmatched characters

        if(diff < 0 && i < s1.length() && Character.isAlphabetic(s1.charAt(i))){
            if(helper(i+1,j,diff+1,s1,s2)){
                return dp[i][j][diff+999] = true;
            }
        }

        // Case is diff is zero
        if(diff == 0 && i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)){
            if(helper(i+1,j+1,diff,s1,s2)){
                return dp[i][j][diff+999] = true;
            }
        }

        return dp[i][j][diff+999] = false;
    }
}