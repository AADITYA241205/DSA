class Solution {

    public void helper(int i , int sum , int target , List<Integer> arr, List<List<Integer>> ans , int[] cand){
        if(sum==target){
            ans.add(new ArrayList<>(arr));
            return;
        }
        if(sum>target || i==cand.length)return;
        arr.add(cand[i]);
        helper(i,sum+cand[i],target,arr,ans,cand);
        arr.remove(arr.size()-1);
        helper(i+1,sum,target,arr,ans,cand);

    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();

         helper(0,0,target,arr,ans,candidates);

         return ans;
        
    }
}