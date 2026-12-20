class Bank {
    long[] balance;
    public Bank(long[] balance) {
        this.balance = balance;
    }
    
    public boolean transfer(int acc1, int acc2, long money) {
        if(acc1 > balance.length || acc2 > balance.length){
            return false;
        }
        if(balance[acc1-1] >= money){
            balance[acc2-1] += money;
            balance[acc1-1] -= money;
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean deposit(int account, long money) {
        if(account > balance.length){
            return false;
        }
        balance[account-1] += money;
        return true;
    }
    
    public boolean withdraw(int account, long money) {
        if(account > balance.length){
            return false;
        }
        if(balance[account-1] >= money){
            balance[account-1] -= money;
            return true;
        }
        else{
            return false;
        }
    }
}

/**
 * Your Bank object will be instantiated and called as such:
 * Bank obj = new Bank(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */