class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        } 
       boolean ans = false;
       int rev = 0;
       int q = x ;

        while(q>0){
            int rem = q%10;
            rev = rev*10 + rem;
            q/=10;
        }
        if (rev == x){
            ans = true;
        }
        return ans;
    }
}