class Solution {
    public int func(int n , int s , int p){
        if(n<=0){
            return p-s;
        }
        return func(n/10,s+= n%10,p*= n%10);
    }
    public int subtractProductAndSum(int n) {
        return func(n,0,1);
    }
}