class Solution {
    public void helper(List<List<Integer>> ans , List<Integer> arr, int target , int i , int[] candidates){

        if(target==0){
            ans.add(new ArrayList<>(arr));
            return;
        }
        if(target<0 || i==candidates.length){
            return;
        }

        arr.add(candidates[i]);
        helper(ans,arr,target-candidates[i],i+1,candidates);
        while(i+1<candidates.length && candidates[i]==candidates[i+1])i++;
        arr.remove(arr.size()-1);
        helper(ans,arr,target,i+1,candidates);

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();

        helper(ans,arr,target,0,candidates);

        return ans;   
    }
}