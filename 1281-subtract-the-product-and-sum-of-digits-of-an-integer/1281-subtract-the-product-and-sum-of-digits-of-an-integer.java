class Solution {
    int product = 1;
    int sum =0;
    public int subtractProductAndSum(int n) {
        helper(n);
        return product-sum;
    }

    void helper(int n){
        if(n==0) return;
        int d = n%10;
        product*=d;
        sum+=d;
        helper(n/10);
    }
}