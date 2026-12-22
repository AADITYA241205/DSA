class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> ans = new ArrayList<>();
        helper(n,0,0,ans,"");

        return ans;
    }
    public void helper(int n,int c , int o , List<String> ans , String str){
        if(str.length()== 2*n){
            ans.add(str);
            return;
        }

        if(o<n){
            helper(n,c,o+1,ans,str+'(');
        }

        if(c<o){
            
            helper(n,c+1,o,ans,str+')');
        }

    }
}