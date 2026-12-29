class Solution {

    public void helper(int i, int target , List<Integer> arr, List<List<Integer>> ans , int[] cand){
        if(0==target){
            ans.add(new ArrayList<>(arr));
            return;
        }
        if(0>target || i==cand.length)return;
        arr.add(cand[i]);
        helper(i,target-cand[i],arr,ans,cand);
        arr.remove(arr.size()-1);
        helper(i+1,target,arr,ans,cand);

    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();

         helper(0,target,arr,ans,candidates);

         return ans;
        
    }
}