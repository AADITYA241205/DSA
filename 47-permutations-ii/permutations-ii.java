class Solution {
    Set<List<Integer>> ans;
    public List<List<Integer>> permuteUnique(int[] nums) {

        ans = new HashSet<>();
        List<Integer> ls = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];

        helper(ls, nums, vis);

        for(List<Integer> i:ans){
            adj.add(i);
        }

        return adj;

    }

    public void helper(List<Integer> ls, int[] nums, boolean[] vis) {
        if (ls.size() == nums.length) {
            ans.add(new ArrayList(ls));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (vis[i] == false) {
                vis[i] = true;
                ls.add(nums[i]);
                helper(ls, nums, vis);
                ls.remove(ls.size()-1);
                vis[i] = false;
            }
        }

    }

}