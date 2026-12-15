class Solution {
    public int func(int n , int s , int p){
        if(n<=0){
            return p-s;
        }
        s += n%10;
        p *= n%10;
        return func(n/10,s,p);
    }
    public int subtractProductAndSum(int n) {
        return func(n,0,1);
    }
}