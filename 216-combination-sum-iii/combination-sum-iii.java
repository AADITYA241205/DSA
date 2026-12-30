class Solution {

    public void helper(List<List<Integer>> ans, List<Integer> arr , int k , int n , int i){
        if(n==0 && k==0){
            ans.add(new ArrayList<>(arr));
        }
        if(k==0 || n<0 || i>9){
            return ;
        }
        arr.add(i);
        helper(ans,arr,k-1,n-i,i+1);
        arr.remove(arr.size()-1);
        helper(ans,arr,k,n,i+1);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        helper(ans,arr,k,n,1);
        return ans;
    }
}