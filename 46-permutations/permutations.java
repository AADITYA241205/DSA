class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> permute(int[] nums) {

        ans = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];

        // for (int i = 0; i < nums.length; i++) {
        //     vis[i] = true;
        //     ls.add(nums[i]);
            helper(ls, nums, vis);
        //     // ls.clear();
        //     vis[i] = false;
        // }

        return ans;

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